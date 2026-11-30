package dev.piterminal

import javax.xml.parsers.DocumentBuilderFactory
import org.jetbrains.plugins.terminal.agent.DefaultTerminalAgentProvider
import org.jetbrains.plugins.terminal.agent.TerminalAgent
import org.jetbrains.plugins.terminal.agent.TerminalAgentProvider

fun main() {
    val loader = PiTerminalAgentProvider::class.java.classLoader
    val descriptor = checkNotNull(loader.getResourceAsStream("META-INF/plugin.xml")).use {
        DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(it)
    }
    val extensions = descriptor.getElementsByTagName("extensions").item(0)
    check(extensions.attributes.getNamedItem("defaultExtensionNs").nodeValue == "org.jetbrains.plugins.terminal")
    val entry = descriptor.getElementsByTagName("terminalAgentProvider").item(0)
    val implementation = entry.attributes.getNamedItem("implementation").nodeValue
    val provider = Class.forName(implementation).asSubclass(TerminalAgentProvider::class.java)
        .getDeclaredConstructor().newInstance()

    val agents = TerminalAgent.flattenProviders(listOf(DefaultTerminalAgentProvider(), provider))
    val pi = agents.single { it.agentKey == TerminalAgent.AgentKey("pi") }
    check(pi.displayName == "Pi" && pi.binaryName == "pi")
    check("\$HOME/.local/bin" in pi.posixKnownLocationCandidates)
    check(loader.getResource("icons/pi.svg") != null)
    check(pi.icon != null)
    check(agents.any { it.binaryName == "codex" } && agents.any { it.binaryName == "claude" })
    println("Verified Pi provider, icon, and coexistence with the IDE’s bundled agents.")
}
