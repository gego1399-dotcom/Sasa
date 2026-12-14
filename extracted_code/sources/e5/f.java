package e5;

import a5.C1127c;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import dl.G;
import dl.J;
import j5.j;
import j5.n;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public List f43970j;

    /* renamed from: k, reason: collision with root package name */
    public n f43971k;

    /* renamed from: l, reason: collision with root package name */
    public int f43972l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f43973o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f43974p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C3181a f43975q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ n f43976r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ List f43977s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C1127c f43978t;
    public final /* synthetic */ j u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, C3181a c3181a, n nVar, List list, C1127c c1127c, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f43974p = gVar;
        this.f43975q = c3181a;
        this.f43976r = nVar;
        this.f43977s = list;
        this.f43978t = c1127c;
        this.u = jVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f43974p, this.f43975q, this.f43976r, this.f43977s, this.f43978t, this.u, continuation);
        fVar.f43973o = obj;
        return fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        G g8;
        n nVar;
        Bitmap o3;
        List list;
        int size;
        int i10;
        Bj.h.getCOROUTINE_SUSPENDED();
        int i11 = this.n;
        C1127c c1127c = this.f43978t;
        C3181a c3181a = this.f43975q;
        if (i11 == 0) {
            ResultKt.a(obj);
            g8 = (G) this.f43973o;
            Drawable drawable = c3181a.f43937a;
            boolean z5 = drawable instanceof BitmapDrawable;
            nVar = this.f43976r;
            if (z5) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (ArraysKt.s(n5.f.f52153a, config)) {
                    o3 = bitmap;
                    c1127c.getClass();
                    list = this.f43977s;
                    size = list.size();
                    i10 = 0;
                }
            }
            o3 = AbstractC2205j0.o(drawable, nVar.f49903b, nVar.f49904c, nVar.f49905d, nVar.f49906e);
            c1127c.getClass();
            list = this.f43977s;
            size = list.size();
            i10 = 0;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            size = this.m;
            i10 = this.f43972l;
            nVar = this.f43971k;
            list = this.f43970j;
            g8 = (G) this.f43973o;
            ResultKt.a(obj);
            o3 = (Bitmap) obj;
            J.m(g8.getCoroutineContext());
        }
        if (i10 >= size) {
            c1127c.getClass();
            return new C3181a(new BitmapDrawable(this.u.f49877a.getResources(), o3), c3181a.f43938b, c3181a.f43939c, c3181a.f43940d);
        }
        int i12 = i10 + 1;
        if (list.get(i10) != null) {
            throw new ClassCastException();
        }
        k5.f fVar = nVar.f49904c;
        this.f43973o = g8;
        this.f43970j = list;
        this.f43971k = nVar;
        this.f43972l = i12;
        this.m = size;
        this.n = 1;
        throw null;
    }
}
