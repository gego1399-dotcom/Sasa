package jk;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: jk.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3988q {

    /* renamed from: a, reason: collision with root package name */
    public static final C3988q f50247a = new C3988q();

    public static final C3968J a(String internalName, String str, String str2, String str3) {
        ArrayList arrayList = AbstractC3971M.f50205a;
        C5435f e10 = C5435f.e(str);
        String jvmDescriptor = str + '(' + str2 + ')' + str3;
        Intrinsics.d(internalName, "internalName");
        Intrinsics.d(jvmDescriptor, "jvmDescriptor");
        return new C3968J(e10, internalName + '.' + jvmDescriptor);
    }
}
