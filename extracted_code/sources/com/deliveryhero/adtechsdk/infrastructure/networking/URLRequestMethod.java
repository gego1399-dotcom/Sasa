package com.deliveryhero.adtechsdk.infrastructure.networking;

import Dj.a;
import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/networking/URLRequestMethod;", "", "<init>", "(Ljava/lang/String;I)V", "POST", "GET", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class URLRequestMethod {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ URLRequestMethod[] $VALUES;
    public static final URLRequestMethod POST = new URLRequestMethod("POST", 0);
    public static final URLRequestMethod GET = new URLRequestMethod("GET", 1);

    private static final /* synthetic */ URLRequestMethod[] $values() {
        return new URLRequestMethod[]{POST, GET};
    }

    static {
        URLRequestMethod[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private URLRequestMethod(String str, int i10) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static URLRequestMethod valueOf(String str) {
        return (URLRequestMethod) Enum.valueOf(URLRequestMethod.class, str);
    }

    public static URLRequestMethod[] values() {
        return (URLRequestMethod[]) $VALUES.clone();
    }
}
