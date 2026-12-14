package Tc;

import Ig.C0520f;
import Ig.J;
import Ig.M;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.checkout.components.insight.data.dto.EventData$LogEvent;
import com.checkout.components.insight.data.dto.EventData$MetricEvent;
import com.checkout.components.insight.data.dto.EventData$ProductEvent;
import com.checkout.components.interfaces.insight.EventType;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import rh.InterfaceC4723b;
import x8.AbstractC5192a;
import z9.C5405b;
import z9.C5407d;

/* loaded from: classes3.dex */
public class e implements InterfaceC4723b, C6.g, Dm.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15727a;

    public /* synthetic */ e(int i10) {
        this.f15727a = i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r3.equals("r5") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        r4 = new kotlin.text.Regex("[^a-z]+").d(r4, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r3.equals("r4") == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r3, java.lang.String r4, java.util.HashMap r5) {
        /*
            java.util.HashMap r0 = Aa.d.f712e
            int r0 = r3.hashCode()
            r1 = 0
            switch(r0) {
                case 3585: goto L5e;
                case 3586: goto L47;
                case 3587: goto L3e;
                case 3588: goto Lc;
                default: goto La;
            }
        La:
            goto L84
        Lc:
            java.lang.String r0 = "r6"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L16
            goto L84
        L16:
            java.lang.String r0 = "-"
            boolean r2 = kotlin.text.StringsKt.w1(r4, r0, r1)
            if (r2 == 0) goto L84
            kotlin.text.Regex r2 = new kotlin.text.Regex
            r2.<init>(r0)
            java.util.List r4 = r2.f(r1, r4)
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.String[] r0 = new java.lang.String[r1]
            java.lang.Object[] r4 = r4.toArray(r0)
            if (r4 == 0) goto L36
            java.lang.String[] r4 = (java.lang.String[]) r4
            r4 = r4[r1]
            goto L84
        L36:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<T>"
            r3.<init>(r4)
            throw r3
        L3e:
            java.lang.String r0 = "r5"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L50
            goto L84
        L47:
            java.lang.String r0 = "r4"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L50
            goto L84
        L50:
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = "[^a-z]+"
            r0.<init>(r1)
            java.lang.String r1 = ""
            java.lang.String r4 = r0.d(r4, r1)
            goto L84
        L5e:
            java.lang.String r0 = "r3"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L67
            goto L84
        L67:
            java.lang.String r0 = "m"
            boolean r2 = kotlin.text.p.m1(r4, r0, r1)
            if (r2 != 0) goto L83
            java.lang.String r2 = "b"
            boolean r2 = kotlin.text.p.m1(r4, r2, r1)
            if (r2 != 0) goto L83
            java.lang.String r2 = "ge"
            boolean r4 = kotlin.text.p.m1(r4, r2, r1)
            if (r4 == 0) goto L80
            goto L83
        L80:
            java.lang.String r4 = "f"
            goto L84
        L83:
            r4 = r0
        L84:
            r5.put(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Tc.e.a(java.lang.String, java.lang.String, java.util.HashMap):void");
    }

    public static void d(Activity activity) {
        View d7;
        int hashCode = activity.hashCode();
        HashMap hashMap = Aa.d.f712e;
        Integer valueOf = Integer.valueOf(hashCode);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            obj = new Aa.d(activity);
            hashMap.put(valueOf, obj);
        }
        Aa.d dVar = (Aa.d) obj;
        if (dVar.f716d.getAndSet(true) || (d7 = Ha.k.d((Activity) dVar.f715c.get())) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = d7.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalFocusChangeListener(dVar);
        }
    }

    @Override // C6.g
    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // Dm.a
    public Map c() {
        return null;
    }

    @Override // Dm.a
    public void clear() {
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f15727a) {
            case 6:
                Ul.b bVar = new Ul.b();
                bVar.f16413c = 1;
                return bVar;
            case 7:
                J j10 = new J(0);
                List list = Collections.EMPTY_LIST;
                String value = EventType.LOG.getValue();
                if (value == null) {
                    throw new NullPointerException("label == null");
                }
                if (list.contains(value)) {
                    throw new IllegalArgumentException("Labels must be unique.");
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(value);
                ArrayList arrayList2 = new ArrayList(list);
                arrayList2.add(EventData$LogEvent.class);
                j10.c(new Jg.a(AbstractC5192a.class, "type", arrayList, arrayList2).b(EventType.PRODUCT_EVENT.getValue(), EventData$ProductEvent.class).b(EventType.METRIC.getValue(), EventData$MetricEvent.class));
                j10.c(new C0520f(6));
                return new M(j10);
            case 12:
                Ul.b bVar2 = new Ul.b();
                bVar2.f16413c = 1;
                return bVar2;
            case 13:
                J j11 = new J(0);
                j11.c(new C0520f(6));
                return new M(j11);
            case 15:
                return new N9.b();
            case 19:
                return new C5405b();
            default:
                return new C5407d();
        }
    }

    @Override // Dm.a
    public void k(Map map) {
    }
}
