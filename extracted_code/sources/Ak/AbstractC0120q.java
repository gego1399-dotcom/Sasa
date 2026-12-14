package Ak;

import java.io.Serializable;
import java.util.Collections;

/* renamed from: Ak.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0120q extends AbstractC0105b implements Serializable {
    public static C0119p e(AbstractC0105b abstractC0105b, AbstractC0105b abstractC0105b2, int i10, T t9, Class cls) {
        return new C0119p(abstractC0105b, Collections.EMPTY_LIST, abstractC0105b2, new C0118o(i10, t9, true), cls);
    }

    public static C0119p f(AbstractC0105b abstractC0105b, Object obj, AbstractC0105b abstractC0105b2, int i10, T t9, Class cls) {
        return new C0119p(abstractC0105b, obj, abstractC0105b2, new C0118o(i10, t9, false), cls);
    }
}
