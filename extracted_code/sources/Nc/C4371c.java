package nc;

import java.util.HashSet;
import y.C5263f;

/* renamed from: nc.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4371c extends y1 {

    /* renamed from: e, reason: collision with root package name */
    public String f52577e;

    /* renamed from: f, reason: collision with root package name */
    public HashSet f52578f;

    /* renamed from: g, reason: collision with root package name */
    public C5263f f52579g;

    /* renamed from: h, reason: collision with root package name */
    public Long f52580h;

    /* renamed from: i, reason: collision with root package name */
    public Long f52581i;

    @Override // nc.y1
    public final void E() {
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final java.util.ArrayList F(java.lang.String r41, java.util.List r42, java.util.List r43, java.lang.Long r44, java.lang.Long r45, boolean r46) {
        /*
            Method dump skipped, instructions count: 2808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4371c.F(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long, boolean):java.util.ArrayList");
    }

    public final M1 G(Integer num) {
        if (this.f52579g.containsKey(num)) {
            return (M1) this.f52579g.get(num);
        }
        M1 m12 = new M1(this, this.f52577e);
        this.f52579g.put(num, m12);
        return m12;
    }
}
