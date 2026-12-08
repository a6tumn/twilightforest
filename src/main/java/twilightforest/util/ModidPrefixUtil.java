package twilightforest.util;

import twilightforest.TFCommon;
import tamaized.beanification.Component;

@Component
public class ModidPrefixUtil {

	public String stringPrefix(String suffix) {
		return TFCommon.ID.concat(":").concat(suffix);
	}

}
