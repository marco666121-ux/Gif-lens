package tech.opena.giflens

/**
 * Configure your own Gemini and GIPHY API keys before building locally.
 * Never commit personal API keys to a public repository.
 */
internal object SecretVault {
    fun geminiKey(): String = ""

    fun giphyKey(): String = ""
}
