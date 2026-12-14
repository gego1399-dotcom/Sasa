package l1;

import android.text.Layout;
import android.text.TextPaint;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.M;
import d1.r;
import d1.w;
import dc.C2914i0;
import e1.C3159h;
import e1.C3162k;
import h0.O0;
import h1.InterfaceC3529h;
import io.flutter.plugin.platform.y;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class d implements r {

    /* renamed from: a, reason: collision with root package name */
    public final String f51188a;

    /* renamed from: b, reason: collision with root package name */
    public final M f51189b;

    /* renamed from: c, reason: collision with root package name */
    public final List f51190c;

    /* renamed from: d, reason: collision with root package name */
    public final List f51191d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3529h f51192e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC4633e f51193f;

    /* renamed from: g, reason: collision with root package name */
    public final e f51194g;

    /* renamed from: h, reason: collision with root package name */
    public final CharSequence f51195h;

    /* renamed from: i, reason: collision with root package name */
    public final C3162k f51196i;

    /* renamed from: j, reason: collision with root package name */
    public C2914i0 f51197j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f51198k;

    /* renamed from: l, reason: collision with root package name */
    public final int f51199l;

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0395, code lost:
    
        if ((r5.f41650b.f41711c & 1095216660480L) == 0) goto L423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x009f, code lost:
    
        if (r8 == 1) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0851 A[LOOP:6: B:270:0x084f->B:271:0x0851, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ad  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, l1.d] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v59, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(java.lang.String r40, d1.M r41, java.util.List r42, java.util.List r43, h1.InterfaceC3529h r44, q1.InterfaceC4633e r45) {
        /*
            Method dump skipped, instructions count: 2226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.d.<init>(java.lang.String, d1.M, java.util.List, java.util.List, h1.h, q1.e):void");
    }

    @Override // d1.r
    public final boolean a() {
        C2914i0 c2914i0 = this.f51197j;
        if (c2914i0 != null ? c2914i0.o() : false) {
            return true;
        }
        if (!this.f51198k) {
            w wVar = this.f51189b.f41651c;
            y yVar = i.f51213a;
            y yVar2 = i.f51213a;
            O0 o02 = (O0) yVar2.f47495b;
            if (o02 != null) {
                Intrinsics.checkNotNull(o02);
            } else if (h2.j.d()) {
                o02 = yVar2.f();
                yVar2.f47495b = o02;
                Intrinsics.checkNotNull(o02);
            } else {
                o02 = j.f51214a;
            }
            if (((Boolean) o02.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // d1.r
    public final float g() {
        return this.f51196i.c();
    }

    @Override // d1.r
    public final float h() {
        float f6;
        C3162k c3162k = this.f51196i;
        float f10 = c3162k.f43880e;
        TextPaint textPaint = c3162k.f43877b;
        if (!Float.isNaN(f10)) {
            return c3162k.f43880e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = c3162k.f43876a;
        lineInstance.setText(new C3159h(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new I3.d(15));
        int i10 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i10), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue() < next - i10) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i10), Integer.valueOf(next)));
                }
            }
            i10 = next;
        }
        if (priorityQueue.isEmpty()) {
            f6 = BitmapDescriptorFactory.HUE_RED;
        } else {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Pair pair2 = (Pair) it.next();
            float desiredWidth = Layout.getDesiredWidth(c3162k.b(), ((Number) pair2.f50799a).intValue(), ((Number) pair2.f50800b).intValue(), textPaint);
            while (it.hasNext()) {
                Pair pair3 = (Pair) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(c3162k.b(), ((Number) pair3.f50799a).intValue(), ((Number) pair3.f50800b).intValue(), textPaint));
            }
            f6 = desiredWidth;
        }
        c3162k.f43880e = f6;
        return f6;
    }
}
