package Ja;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f8439a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f8440b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f8441c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f8442d;

    static {
        d dVar = new d("OPERATION_SUCCESS", 0);
        f8439a = dVar;
        d dVar2 = new d("SERVICE_NOT_AVAILABLE", 1);
        f8440b = dVar2;
        d dVar3 = new d("SERVICE_ERROR", 2);
        f8441c = dVar3;
        f8442d = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String value) {
        Intrinsics.d(value, "value");
        return (d) Enum.valueOf(d.class, value);
    }

    public static d[] values() {
        return (d[]) Arrays.copyOf(f8442d, 3);
    }
}
