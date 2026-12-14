package d6;

import Rj.x;
import com.braze.triggers.events.b;
import com.braze.triggers.managers.f;
import f2.C3255e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* renamed from: d6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2868a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41847a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41848b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41849c;

    public /* synthetic */ C2868a(int i10, Object obj, Object obj2) {
        this.f41847a = i10;
        this.f41848b = obj;
        this.f41849c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41847a) {
            case 0:
                return com.braze.support.delegates.a.a(this.f41848b, (x) this.f41849c);
            case 1:
                return com.braze.triggers.managers.a.a((String) this.f41848b, (C3255e) this.f41849c);
            default:
                return f.a((b) this.f41848b, (Ref.ObjectRef) this.f41849c);
        }
    }
}
