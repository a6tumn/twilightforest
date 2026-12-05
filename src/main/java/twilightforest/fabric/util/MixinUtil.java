package twilightforest.fabric.util;

public final class MixinUtil {

	public static AssertionError createInjectionError(Class<?> current, Class<?> extension) {
		return new AssertionError("Class " + current.getName() + " does not implement all required extension methods declared in " + extension.getName() + "!");
	}
}
