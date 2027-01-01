package io.github.misterslime.astralysis;

import io.github.misterslime.astralysis.registry.ModEffects;
import io.github.misterslime.astralysis.registry.ModEntityTypes;
import io.github.misterslime.astralysis.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Astralysis implements ModInitializer {
	public static final String ID = "astralysis";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		//LOGGER.info("[Mod ID] pretty pink princess ponies prancing perpendicular");
		ModEntityTypes.initialize();
		ModEffects.initialize();
		ModItems.initialize();
	}
}
