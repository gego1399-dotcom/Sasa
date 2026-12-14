package Vj;

import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class c extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final c f17070c = new c(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String obj2;
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.d(entry, "entry");
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof boolean[]) {
            obj2 = Arrays.toString((boolean[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof char[]) {
            obj2 = Arrays.toString((char[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof byte[]) {
            obj2 = Arrays.toString((byte[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof short[]) {
            obj2 = Arrays.toString((short[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof int[]) {
            obj2 = Arrays.toString((int[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof float[]) {
            obj2 = Arrays.toString((float[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof long[]) {
            obj2 = Arrays.toString((long[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof double[]) {
            obj2 = Arrays.toString((double[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else if (value instanceof Object[]) {
            obj2 = Arrays.toString((Object[]) value);
            Intrinsics.c(obj2, "toString(this)");
        } else {
            obj2 = value.toString();
        }
        return str + '=' + obj2;
    }
}
