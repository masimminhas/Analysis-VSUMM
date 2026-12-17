package tools.vitruv.methodologisttemplate.fta;

import java.util.HashMap;
import java.util.Map;

import fta.IntermediateEvent;

/**
 * In-run registry mapping a component base-name to its single canonical FTA
 * {@link IntermediateEvent}. Enables <em>order-independent</em> per-component
 * deduplication across the five analysis &rarr; FTA reactions
 * (sysml / ros / fmea / hara / stpa): whichever reaction fires first for a
 * given component creates the canonical event and registers it here; every
 * later reaction for the same component looks it up and reuses it instead of
 * minting a parallel event.
 *
 * <p>Scope is a single JVM run. {@code MultiViewSaveBridge} / {@code
 * AEBDemoRunner} build the V-SUM from scratch in a fresh process, so the map
 * starts empty and is rebuilt as reactions fire; it is intentionally not
 * persisted across processes. {@link #reset()} is provided for harnesses that
 * build several independent V-SUMs in one process.
 */
public final class FtaDedup {

    private static final Map<String, IntermediateEvent> CANONICAL = new HashMap<>();

    private FtaDedup() {
    }

    /** The canonical event for {@code component}, or {@code null} if none yet. */
    public static IntermediateEvent get(String component) {
        return CANONICAL.get(component);
    }

    /** Whether a canonical event has already been registered for {@code component}. */
    public static boolean has(String component) {
        return CANONICAL.containsKey(component);
    }

    /** Register {@code event} as the canonical event for {@code component}. */
    public static void put(String component, IntermediateEvent event) {
        CANONICAL.put(component, event);
    }

    /** Clear the registry (call between independent V-SUMs in the same process). */
    public static void reset() {
        CANONICAL.clear();
    }

    /**
     * Derive a component base-name from a raw element name by stripping the
     * naming decorations the analysis reactions add:
     * {@code "UCA_"} prefix and {@code "_Malfunction"} suffix. Block / node /
     * FMEA-item names are already base names and pass through unchanged.
     */
    public static String baseName(String raw) {
        if (raw == null) {
            return null;
        }
        String n = raw;
        if (n.startsWith("UCA_")) {
            n = n.substring("UCA_".length());
        }
        if (n.endsWith("_Malfunction")) {
            n = n.substring(0, n.length() - "_Malfunction".length());
        }
        return n;
    }

    /**
     * True iff {@code ucaName} is an auto-derived "malfunction" UCA
     * (e.g. {@code UCA_SensorSuite_Malfunction}) that should be folded into the
     * component's canonical event. Hand-authored UCAs (e.g.
     * {@code UCA1_NoBrakeWhenObstacleClose}) return false and keep their own event.
     */
    public static boolean isMalfunctionUca(String ucaName) {
        return ucaName != null && ucaName.startsWith("UCA_") && ucaName.endsWith("_Malfunction");
    }
}
