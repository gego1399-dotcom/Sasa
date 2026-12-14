package Ak;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: Ak.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0113j {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f926b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Map f927a;

    static {
        new C0113j(0);
    }

    public C0113j() {
        this.f927a = new HashMap();
    }

    public final void a(C0119p c0119p) {
        this.f927a.put(new C0112i(c0119p.f941d.f935a, c0119p.f938a), c0119p);
    }

    public C0113j(int i10) {
        this.f927a = Collections.EMPTY_MAP;
    }
}
