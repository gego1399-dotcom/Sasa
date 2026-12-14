package j5;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.lifecycle.InterfaceC1349x;
import dl.AbstractC3026C;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import l5.C4142a;
import m5.C4210a;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f49852a;

    /* renamed from: b, reason: collision with root package name */
    public C3922b f49853b;

    /* renamed from: c, reason: collision with root package name */
    public Object f49854c;

    /* renamed from: d, reason: collision with root package name */
    public C4142a f49855d;

    /* renamed from: e, reason: collision with root package name */
    public i f49856e;

    /* renamed from: f, reason: collision with root package name */
    public final List f49857f;

    /* renamed from: g, reason: collision with root package name */
    public final Gl.q f49858g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f49859h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f49860i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f49861j;

    /* renamed from: k, reason: collision with root package name */
    public final ai.n f49862k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f49863l;
    public Drawable m;
    public Integer n;

    /* renamed from: o, reason: collision with root package name */
    public Drawable f49864o;

    /* renamed from: p, reason: collision with root package name */
    public Integer f49865p;

    /* renamed from: q, reason: collision with root package name */
    public Drawable f49866q;

    /* renamed from: r, reason: collision with root package name */
    public androidx.lifecycle.r f49867r;

    /* renamed from: s, reason: collision with root package name */
    public k5.g f49868s;

    /* renamed from: t, reason: collision with root package name */
    public int f49869t;

    public h(Context context) {
        this.f49852a = context;
        this.f49853b = n5.d.f52151a;
        this.f49854c = null;
        this.f49855d = null;
        this.f49856e = null;
        this.f49857f = CollectionsKt.emptyList();
        this.f49858g = null;
        this.f49859h = null;
        this.f49860i = true;
        this.f49861j = true;
        this.f49862k = null;
        this.f49863l = null;
        this.m = null;
        this.n = null;
        this.f49864o = null;
        this.f49865p = null;
        this.f49866q = null;
        this.f49867r = null;
        this.f49868s = null;
        this.f49869t = 0;
    }

    public final j a() {
        AbstractC3026C abstractC3026C;
        Object obj;
        Object obj2 = this.f49854c;
        if (obj2 == null) {
            obj2 = l.f49900b;
        }
        Object obj3 = obj2;
        C4142a c4142a = this.f49855d;
        i iVar = this.f49856e;
        C3922b c3922b = this.f49853b;
        Bitmap.Config config = c3922b.f49842g;
        int i10 = c3922b.f49841f;
        C4210a c4210a = c3922b.f49840e;
        Gl.q qVar = this.f49858g;
        Gl.r d7 = qVar == null ? null : qVar.d();
        if (d7 == null) {
            d7 = n5.f.f52155c;
        } else {
            Bitmap.Config[] configArr = n5.f.f52153a;
        }
        Gl.r rVar = d7;
        LinkedHashMap linkedHashMap = this.f49859h;
        r rVar2 = linkedHashMap == null ? null : new r(com.bumptech.glide.d.P(linkedHashMap));
        if (rVar2 == null) {
            rVar2 = r.f49923b;
        }
        r rVar3 = rVar2;
        C3922b c3922b2 = this.f49853b;
        boolean z5 = c3922b2.f49843h;
        c3922b2.getClass();
        C3922b c3922b3 = this.f49853b;
        int i11 = c3922b3.f49844i;
        int i12 = c3922b3.f49845j;
        int i13 = c3922b3.f49846k;
        AbstractC3026C abstractC3026C2 = c3922b3.f49836a;
        AbstractC3026C abstractC3026C3 = c3922b3.f49837b;
        AbstractC3026C abstractC3026C4 = c3922b3.f49838c;
        AbstractC3026C abstractC3026C5 = c3922b3.f49839d;
        androidx.lifecycle.r rVar4 = this.f49867r;
        Context context = this.f49852a;
        if (rVar4 == null) {
            C4142a c4142a2 = this.f49855d;
            abstractC3026C = abstractC3026C5;
            Object context2 = c4142a2 instanceof C4142a ? c4142a2.f51282b.getContext() : context;
            while (true) {
                if (context2 instanceof InterfaceC1349x) {
                    rVar4 = ((InterfaceC1349x) context2).getLifecycle();
                    break;
                }
                if (!(context2 instanceof ContextWrapper)) {
                    rVar4 = null;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            }
            if (rVar4 == null) {
                rVar4 = g.f49850b;
            }
        } else {
            abstractC3026C = abstractC3026C5;
        }
        androidx.lifecycle.r rVar5 = rVar4;
        k5.g gVar = this.f49868s;
        if (gVar == null) {
            C4142a c4142a3 = this.f49855d;
            if (c4142a3 instanceof C4142a) {
                ImageView imageView = c4142a3.f51282b;
                if (imageView != null) {
                    ImageView.ScaleType scaleType = imageView.getScaleType();
                    obj = obj3;
                    if (scaleType == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX) {
                        k5.f fVar = k5.f.f50531c;
                        gVar = new k5.d();
                    }
                } else {
                    obj = obj3;
                }
                gVar = new k5.e(imageView);
            } else {
                obj = obj3;
                gVar = new k5.c(context);
            }
        } else {
            obj = obj3;
        }
        k5.g gVar2 = gVar;
        int i14 = this.f49869t;
        if (i14 == 0) {
            C4142a c4142a4 = this.f49855d;
            if (!(c4142a4 instanceof C4142a)) {
                c4142a4 = null;
            }
            ImageView imageView2 = c4142a4 == null ? null : c4142a4.f51282b;
            if (imageView2 instanceof ImageView) {
                Bitmap.Config[] configArr2 = n5.f.f52153a;
                ImageView.ScaleType scaleType2 = imageView2.getScaleType();
                int i15 = scaleType2 == null ? -1 : n5.e.f52152a[scaleType2.ordinal()];
                if (i15 != 1 && i15 != 2 && i15 != 3 && i15 != 4) {
                    i14 = 1;
                }
            }
            i14 = 2;
        }
        int i16 = i14;
        ai.n nVar = this.f49862k;
        o oVar = nVar == null ? null : new o(com.bumptech.glide.d.P(nVar.f19976a));
        if (oVar == null) {
            oVar = o.f49914b;
        }
        return new j(context, obj, c4142a, iVar, config, i10, this.f49857f, c4210a, rVar, rVar3, this.f49860i, z5, false, this.f49861j, i11, i12, i13, abstractC3026C2, abstractC3026C3, abstractC3026C4, abstractC3026C, rVar5, gVar2, i16, oVar, this.f49863l, this.m, this.n, this.f49864o, this.f49865p, this.f49866q, new C3923c(), this.f49853b);
    }

    public h(j jVar, Context context) {
        this.f49852a = context;
        this.f49853b = jVar.f49871B;
        this.f49854c = jVar.f49878b;
        this.f49855d = jVar.f49879c;
        this.f49856e = jVar.f49880d;
        this.f49857f = jVar.f49882f;
        this.f49858g = jVar.f49884h.r();
        this.f49859h = y.A(jVar.f49885i.f49924a);
        this.f49860i = jVar.f49886j;
        this.f49861j = jVar.m;
        o oVar = jVar.f49894t;
        ai.n nVar = new ai.n();
        nVar.f19976a = y.A(oVar.f49915a);
        this.f49862k = nVar;
        this.f49863l = jVar.u;
        this.m = jVar.f49895v;
        this.n = jVar.f49896w;
        this.f49864o = jVar.f49897x;
        this.f49865p = jVar.f49898y;
        this.f49866q = jVar.f49899z;
        if (jVar.f49877a == context) {
            this.f49867r = jVar.f49892r;
            this.f49868s = jVar.f49893s;
            this.f49869t = jVar.f49876G;
        } else {
            this.f49867r = null;
            this.f49868s = null;
            this.f49869t = 0;
        }
    }
}
