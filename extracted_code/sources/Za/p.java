package za;

import Na.C0607c;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final C0607c f59130a;

    /* renamed from: b, reason: collision with root package name */
    public final String f59131b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f59132c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f59133d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f59134e;

    public p(C0607c c0607c, String str) {
        this.f59130a = c0607c;
        this.f59131b = str;
    }

    public final synchronized void a(e event) {
        try {
            Intrinsics.d(event, "event");
            if (this.f59132c.size() + this.f59133d.size() >= 1000) {
                this.f59134e++;
            } else {
                this.f59132c.add(event);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
