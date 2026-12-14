package gd;

import P4.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3369b f45305a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f45306b;

    /* renamed from: c, reason: collision with root package name */
    public final q f45307c;

    /* renamed from: d, reason: collision with root package name */
    public final int f45308d;

    public r(q qVar, boolean z5, AbstractC3369b abstractC3369b, int i10) {
        this.f45307c = qVar;
        this.f45306b = z5;
        this.f45305a = abstractC3369b;
        this.f45308d = i10;
    }

    public static r a(char c2) {
        return new r(new Zg.a(13, new C3370c(c2)));
    }

    public static r b(String str) {
        y.j("The separator may not be the empty string.", str.length() != 0);
        return str.length() == 1 ? a(str.charAt(0)) : new r(new D2.a(str, 10, false));
    }

    public final List c(CharSequence charSequence) {
        charSequence.getClass();
        Iterator b7 = this.f45307c.b(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            p pVar = (p) b7;
            if (!pVar.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) pVar.next());
        }
    }

    public r(q qVar) {
        this(qVar, false, C3371d.f45290b, Integer.MAX_VALUE);
    }
}
