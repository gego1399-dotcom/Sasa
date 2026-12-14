package Da;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f3463a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f3464b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3465c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3466d;

    public c(String str, b method, a type, String str2, ArrayList arrayList, ArrayList arrayList2, String str3, String str4, String str5) {
        Intrinsics.d(method, "method");
        Intrinsics.d(type, "type");
        this.f3463a = str;
        this.f3464b = arrayList;
        this.f3465c = arrayList2;
        this.f3466d = str5;
    }

    public final String a() {
        return this.f3466d;
    }

    public final List b() {
        List unmodifiableList = Collections.unmodifiableList(this.f3464b);
        Intrinsics.c(unmodifiableList, "unmodifiableList(path)");
        return unmodifiableList;
    }
}
