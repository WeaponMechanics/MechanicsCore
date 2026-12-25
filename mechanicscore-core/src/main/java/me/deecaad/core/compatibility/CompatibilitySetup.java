package me.deecaad.core.compatibility;

import com.cjcrafter.foliascheduler.util.MinecraftVersions;
import org.jetbrains.annotations.Nullable;

public class CompatibilitySetup {

    /**
     * Example return values:
     * 
     * <pre>
     * v1_8_R2
     * v1_11_R1
     * v1_13_R3
     * </pre>
     *
     * @return the server version as string. And for newer versions remove the - after the R
     */
    public String getVersionAsString() {
        return MinecraftVersions.getCurrent().toProtocolString().replace("R-", "R");
    }

    /**
     * @param interfaceClazz the compatibility interface type
     * @param directory the directory in code where compatibility should exist
     * @return the compatible version from given directory
     */
    @Nullable public <T> T getCompatibleVersion(Class<T> interfaceClazz, String directory) {
        String version = getVersionAsString();
        Class<?> compatibilityClass;
        try {
            compatibilityClass = Class.forName(directory + "." + version, false, interfaceClazz.getClassLoader());
        } catch (ClassNotFoundException e) {
            return null;
        }
        try {
            return interfaceClazz.cast(compatibilityClass.getConstructor().newInstance());
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Found compatibility class " + compatibilityClass.getName() + " but failed to instantiate it", e);
        }
    }
}