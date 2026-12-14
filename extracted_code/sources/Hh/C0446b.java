package Hh;

import Em.U;
import java.util.Iterator;

/* renamed from: Hh.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0446b implements io.flutter.embedding.engine.renderer.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6550a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6551b;

    public /* synthetic */ C0446b(int i10, Object obj) {
        this.f6550a = i10;
        this.f6551b = obj;
    }

    private final void c() {
    }

    @Override // io.flutter.embedding.engine.renderer.j
    public final void a() {
        switch (this.f6550a) {
            case 0:
                U u = (U) this.f6551b;
                F1.f activity = ((ComponentCallbacks2C0456l) u.f4403e).getActivity();
                if (activity instanceof io.flutter.embedding.engine.renderer.j) {
                    ((io.flutter.embedding.engine.renderer.j) activity).a();
                }
                u.f4400b = false;
                break;
            case 1:
                w wVar = (w) this.f6551b;
                wVar.f6624i = false;
                Iterator it = wVar.f6623h.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.j) it.next()).a();
                }
                break;
            case 2:
                break;
            default:
                ((io.flutter.embedding.engine.renderer.i) this.f6551b).f47324d = false;
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.j
    public final void b() {
        switch (this.f6550a) {
            case 0:
                U u = (U) this.f6551b;
                F1.f activity = ((ComponentCallbacks2C0456l) u.f4403e).getActivity();
                if (activity instanceof io.flutter.embedding.engine.renderer.j) {
                    ((io.flutter.embedding.engine.renderer.j) activity).b();
                }
                u.f4400b = true;
                u.f4401c = true;
                break;
            case 1:
                w wVar = (w) this.f6551b;
                wVar.f6624i = true;
                Iterator it = wVar.f6623h.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.j) it.next()).b();
                }
                break;
            case 2:
                M m = (M) this.f6551b;
                m.f6541a.setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.i iVar = m.f6542b;
                if (iVar != null) {
                    iVar.f47321a.removeIsDisplayingFlutterUiListener(this);
                    break;
                }
                break;
            default:
                ((io.flutter.embedding.engine.renderer.i) this.f6551b).f47324d = true;
                break;
        }
    }
}
