package im;

import fm.C3322a;
import gm.C3467c;
import ie.i;
import java.util.ArrayList;
import jm.EnumC3996a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lm.C4179a;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final C3322a f47266a;

    public b(C3322a c3322a) {
        this.f47266a = c3322a;
    }

    public Object a(A8.a aVar) {
        i iVar = (i) aVar.f691c;
        StringBuilder sb2 = new StringBuilder("| (+) '");
        C3322a c3322a = this.f47266a;
        sb2.append(c3322a);
        sb2.append('\'');
        iVar.l(sb2.toString());
        try {
            C4179a c4179a = (C4179a) aVar.f695g;
            if (c4179a == null) {
                c4179a = new C4179a();
            }
            return c3322a.f44853d.invoke((pm.a) aVar.f692d, c4179a);
        } catch (Exception e10) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e10);
            sb3.append("\n\t");
            StackTraceElement[] stackTrace = e10.getStackTrace();
            Intrinsics.c(stackTrace, "getStackTrace(...)");
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                Intrinsics.c(className, "getClassName(...)");
                if (StringsKt.w1(className, "sun.reflect", false)) {
                    break;
                }
                arrayList.add(stackTraceElement);
            }
            sb3.append(CollectionsKt.T(arrayList, "\n\t", null, null, null, 62));
            String msg = "* Instance creation error : could not create instance for '" + c3322a + "': " + sb3.toString();
            Intrinsics.d(msg, "msg");
            iVar.p(EnumC3996a.f50276d, msg);
            String msg2 = "Could not create instance for '" + c3322a + '\'';
            Intrinsics.d(msg2, "msg");
            throw new C3467c(msg2, e10);
        }
    }

    public abstract void b();

    public abstract Object c(A8.a aVar);
}
