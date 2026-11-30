package dev.piterminal

import com.intellij.openapi.util.IconLoader
import org.jetbrains.plugins.terminal.agent.TerminalAgent
import org.jetbrains.plugins.terminal.agent.TerminalAgentProvider
import javax.swing.Icon

class PiTerminalAgentProvider : TerminalAgentProvider {
    override fun getTerminalAgents(): List<TerminalAgent> = listOf(PiTerminalAgent)
}

private object PiTerminalAgent : TerminalAgent {
    override val agentKey = TerminalAgent.AgentKey("pi")
    override val displayName = "Pi"
    override val binaryName = "pi"
    override val posixKnownLocationCandidates = listOf("\$HOME/.local/bin")
    override val icon: Icon get() = IconLoader.getIcon("/icons/pi.svg", PiTerminalAgent::class.java)
}
