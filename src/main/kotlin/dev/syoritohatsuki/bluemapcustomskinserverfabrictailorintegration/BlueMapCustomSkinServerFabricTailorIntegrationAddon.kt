package dev.syoritohatsuki.bluemapcustomskinserverfabrictailorintegration

import com.mojang.logging.LogUtils
import de.bluecolored.bluemap.api.BlueMapAPI
import dev.faststats.ErrorTracker
import dev.faststats.Metrics
import dev.faststats.fabric.FabricContext
import dev.syoritohatsuki.bluemapcustomskinserver.integration.IntegrationRegistry
import dev.syoritohatsuki.bluemapcustomskinserverfabrictailorintegration.integration.FabricTailor
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents
import org.slf4j.Logger

object BlueMapCustomSkinServerFabricTailorIntegrationAddon : ModInitializer {
    const val MOD_ID = "bluemap-custom-skin-server-fabric-tailor-integration"
    val ERROR_TRACKER: ErrorTracker = ErrorTracker.contextAware()

    val logger: Logger = LogUtils.getLogger()

    private val context: FabricContext =
        FabricContext.Factory(MOD_ID, "75062f1f08b5c29ac52be16178f6f8bd")
            .metrics(Metrics.Factory::create)
            .errorTrackerService(ERROR_TRACKER)
            .create()

    override fun onInitialize() {
        logger.info("BCSS: Fabric Tailor Integration initialized")

        IntegrationRegistry.register(FabricTailor)

        ServerLifecycleEvents.SERVER_STARTED.register(FabricTailor::provideServer)
    }
}