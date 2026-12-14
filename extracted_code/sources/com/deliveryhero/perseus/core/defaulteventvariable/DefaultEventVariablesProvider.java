package com.deliveryhero.perseus.core.defaulteventvariable;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\r\u001a\u00020\u0006J\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\"\u0010\u0014\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fJ\u001a\u0010\u0014\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006R2\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/deliveryhero/perseus/core/defaulteventvariable/DefaultEventVariablesProvider;", "", "<init>", "()V", "defaultVariableByEventAction", "", "", "getDefaultVariableByEventAction$perseus_release", "()Ljava/util/Map;", "setDefaultVariableByEventAction$perseus_release", "(Ljava/util/Map;)V", "defaultVariable", "getEventVariable", "eventAction", "getDefaultEventVariables", "", "setDefaultEventVariable", "", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "addDefaultEventVariables", Param.MAP, "removeDefaultEventVariable", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DefaultEventVariablesProvider {
    public static final DefaultEventVariablesProvider INSTANCE = new DefaultEventVariablesProvider();
    private static Map<String, Map<String, String>> defaultVariableByEventAction = new ConcurrentHashMap();
    private static Map<String, String> defaultVariable = new ConcurrentHashMap();

    private DefaultEventVariablesProvider() {
    }

    private final synchronized Map<String, String> getEventVariable(String eventAction) {
        Map<String, String> map;
        map = defaultVariableByEventAction.get(eventAction);
        if (map == null) {
            map = new ConcurrentHashMap<>();
            defaultVariableByEventAction.put(eventAction, map);
        }
        return map;
    }

    public final void addDefaultEventVariables(String eventAction, Map<String, String> map) {
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(map, "map");
        getEventVariable(eventAction).putAll(map);
    }

    public final Map<String, String> getDefaultEventVariables(String eventAction) {
        Intrinsics.d(eventAction, "eventAction");
        return y.y(getEventVariable(eventAction));
    }

    public final Map<String, Map<String, String>> getDefaultVariableByEventAction$perseus_release() {
        return defaultVariableByEventAction;
    }

    public final void removeDefaultEventVariable(String eventAction, String key) {
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(key, "key");
        getEventVariable(eventAction).remove(key);
    }

    public final void setDefaultEventVariable(String eventAction, String key, String value) {
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        getEventVariable(eventAction).put(key, value);
    }

    public final void setDefaultVariableByEventAction$perseus_release(Map<String, Map<String, String>> map) {
        Intrinsics.d(map, "<set-?>");
        defaultVariableByEventAction = map;
    }

    public final void addDefaultEventVariables(Map<String, String> map) {
        Intrinsics.d(map, "map");
        defaultVariable.putAll(map);
    }

    public final Map<String, String> getDefaultEventVariables() {
        return y.y(defaultVariable);
    }

    public final void removeDefaultEventVariable(String key) {
        Intrinsics.d(key, "key");
        defaultVariable.remove(key);
    }

    public final void setDefaultEventVariable(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        defaultVariable.put(key, value);
    }
}
