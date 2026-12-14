package org.mp4parser.support;

import de.C2959j;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Throwable f53716a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ e f53717b;

    static {
        try {
            f53717b = new e();
        } catch (Throwable th2) {
            f53716a = th2;
        }
    }

    public static e a() {
        String stringBuffer;
        e eVar = f53717b;
        if (eVar != null) {
            return eVar;
        }
        Throwable th2 = f53716a;
        if (th2 == null) {
            stringBuffer = "org.mp4parser.support.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing org.mp4parser.support.RequiresParseDetailAspect: ");
            stringBuffer2.append(th2);
            stringBuffer = stringBuffer2.toString();
        }
        sm.b bVar = new sm.b(stringBuffer);
        bVar.f54965a = th2;
        throw bVar;
    }

    public static void b(C2959j c2959j) {
        Object obj = c2959j.f42406e;
        if (obj instanceof a) {
            if (((a) obj).isParsed()) {
                return;
            }
            ((a) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + a.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}
