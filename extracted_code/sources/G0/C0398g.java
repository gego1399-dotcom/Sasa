package G0;

import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.huawei.hms.framework.common.ContainerUtils;
import de.C2957h;
import e3.InterfaceC3174a;
import hd.AbstractC3588u;
import hd.l0;
import j$.net.URLEncoder;
import java.lang.reflect.Field;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import mi.C4305p;

/* renamed from: G0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0398g implements InterfaceC3174a, ge.c, ya.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5384a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f5385b;

    public /* synthetic */ C0398g(int i10, ArrayList arrayList) {
        this.f5384a = i10;
        this.f5385b = arrayList;
    }

    public static ArrayList q(DisplayManager displayManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new ArrayList();
        }
        try {
            Field declaredField = DisplayManager.class.getDeclaredField("mGlobal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(displayManager);
            Field declaredField2 = obj.getClass().getDeclaredField("mDisplayListeners");
            declaredField2.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField2.get(obj);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            Field field = null;
            while (it.hasNext()) {
                Object next = it.next();
                if (field == null) {
                    field = next.getClass().getField("mListener");
                    field.setAccessible(true);
                }
                arrayList2.add((DisplayManager.DisplayListener) field.get(next));
            }
            return arrayList2;
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            Log.w("DisplayListenerProxy", "Could not extract WebView's display listeners. " + e10);
            return new ArrayList();
        }
    }

    @Override // e3.InterfaceC3174a
    public hd.J a(long j10) {
        int l10 = l(j10);
        if (l10 == 0) {
            hd.F f6 = hd.J.f46228b;
            return l0.f46302e;
        }
        H3.b bVar = (H3.b) this.f5385b.get(l10 - 1);
        long j11 = bVar.f6128d;
        if (j11 == -9223372036854775807L || j10 < j11) {
            return bVar.f6125a;
        }
        hd.F f10 = hd.J.f46228b;
        return l0.f46302e;
    }

    @Override // e3.InterfaceC3174a
    public long b(long j10) {
        ArrayList arrayList = this.f5385b;
        if (arrayList.isEmpty() || j10 < ((H3.b) arrayList.get(0)).f6126b) {
            return -9223372036854775807L;
        }
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            long j11 = ((H3.b) arrayList.get(i10)).f6126b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                H3.b bVar = (H3.b) arrayList.get(i10 - 1);
                long j12 = bVar.f6128d;
                return (j12 == -9223372036854775807L || j12 > j10) ? bVar.f6126b : j12;
            }
        }
        H3.b bVar2 = (H3.b) AbstractC3588u.i(arrayList);
        long j13 = bVar2.f6128d;
        return (j13 == -9223372036854775807L || j10 < j13) ? bVar2.f6126b : j13;
    }

    @Override // e3.InterfaceC3174a
    public long c(long j10) {
        ArrayList arrayList = this.f5385b;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < ((H3.b) arrayList.get(0)).f6126b) {
            return ((H3.b) arrayList.get(0)).f6126b;
        }
        for (int i10 = 1; i10 < arrayList.size(); i10++) {
            H3.b bVar = (H3.b) arrayList.get(i10);
            long j11 = bVar.f6126b;
            long j12 = bVar.f6126b;
            if (j10 < j11) {
                long j13 = ((H3.b) arrayList.get(i10 - 1)).f6128d;
                return (j13 == -9223372036854775807L || j13 <= j10 || j13 >= j12) ? j12 : j13;
            }
        }
        long j14 = ((H3.b) AbstractC3588u.i(arrayList)).f6128d;
        if (j14 == -9223372036854775807L || j10 >= j14) {
            return Long.MIN_VALUE;
        }
        return j14;
    }

    @Override // e3.InterfaceC3174a
    public void clear() {
        this.f5385b.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // e3.InterfaceC3174a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(H3.b r11, long r12) {
        /*
            r10 = this;
            java.util.ArrayList r0 = r10.f5385b
            long r1 = r11.f6126b
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L11
            r5 = r7
            goto L12
        L11:
            r5 = r6
        L12:
            P4.y.k(r5)
            int r5 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r5 > 0) goto L25
            long r8 = r11.f6128d
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 == 0) goto L23
            int r3 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r3 >= 0) goto L25
        L23:
            r3 = r7
            goto L26
        L25:
            r3 = r6
        L26:
            int r4 = r0.size()
            int r4 = r4 - r7
        L2b:
            if (r4 < 0) goto L4e
            java.lang.Object r5 = r0.get(r4)
            H3.b r5 = (H3.b) r5
            long r8 = r5.f6126b
            int r5 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r5 < 0) goto L3e
            int r4 = r4 + r7
            r0.add(r4, r11)
            return r3
        L3e:
            java.lang.Object r5 = r0.get(r4)
            H3.b r5 = (H3.b) r5
            long r8 = r5.f6126b
            int r5 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r5 > 0) goto L4b
            r3 = r6
        L4b:
            int r4 = r4 + (-1)
            goto L2b
        L4e:
            r0.add(r6, r11)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: G0.C0398g.d(H3.b, long):boolean");
    }

    @Override // ya.u
    public void e(String str, String value) {
        Intrinsics.d(value, "value");
        this.f5385b.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(value, Constants.ENCODING)}, 2)));
    }

    @Override // ge.c
    public Object f(C2957h c2957h, Object obj, Object obj2) {
        switch (this.f5384a) {
            case 8:
                this.f5385b.add(obj);
                break;
            default:
                this.f5385b.add(new AbstractMap.SimpleImmutableEntry(c2957h, obj));
                break;
        }
        return null;
    }

    @Override // e3.InterfaceC3174a
    public void g(long j10) {
        ArrayList arrayList = this.f5385b;
        int l10 = l(j10);
        if (l10 == 0) {
            return;
        }
        long j11 = ((H3.b) arrayList.get(l10 - 1)).f6128d;
        if (j11 == -9223372036854775807L || j11 >= j10) {
            l10--;
        }
        arrayList.subList(0, l10).clear();
    }

    public void h(Object value, String str) {
        switch (this.f5384a) {
            case 12:
                Intrinsics.d(value, "value");
                this.f5385b.add(str + ContainerUtils.KEY_VALUE_DELIMITER + value);
                break;
            default:
                Intrinsics.d(value, "value");
                this.f5385b.add(str + ContainerUtils.KEY_VALUE_DELIMITER + value);
                break;
        }
    }

    public void i(Object obj) {
        this.f5385b.add(obj);
    }

    public void j(Object obj) {
        ArrayList arrayList = this.f5385b;
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public synchronized C6.l k(Class cls) {
        int size = this.f5385b.size();
        for (int i10 = 0; i10 < size; i10++) {
            T6.d dVar = (T6.d) this.f5385b.get(i10);
            if (dVar.f15667a.isAssignableFrom(cls)) {
                return dVar.f15668b;
            }
        }
        return null;
    }

    public int l(long j10) {
        ArrayList arrayList = this.f5385b;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (j10 < ((H3.b) arrayList.get(i10)).f6126b) {
                return i10;
            }
        }
        return arrayList.size();
    }

    public synchronized ArrayList m(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator it = this.f5385b.iterator();
        while (it.hasNext()) {
            Q6.b bVar = (Q6.b) it.next();
            if ((bVar.f12787a.isAssignableFrom(cls) && cls2.isAssignableFrom(bVar.f12788b)) && !arrayList.contains(bVar.f12788b)) {
                arrayList.add(bVar.f12788b);
            }
        }
        return arrayList;
    }

    public void n(float f6, float f10) {
        this.f5385b.add(new n(f6, f10));
    }

    public void o(DisplayManager displayManager) {
        ArrayList q5 = q(displayManager);
        q5.removeAll(this.f5385b);
        if (q5.isEmpty()) {
            return;
        }
        Iterator it = q5.iterator();
        while (it.hasNext()) {
            displayManager.unregisterDisplayListener((DisplayManager.DisplayListener) it.next());
            displayManager.registerDisplayListener(new C4305p(q5, displayManager), null);
        }
    }

    public void p(DisplayManager displayManager) {
        this.f5385b = q(displayManager);
    }

    public C0398g(int i10) {
        this.f5384a = 10;
        this.f5385b = new ArrayList(i10);
    }

    public C0398g(int i10, byte b7) {
        this.f5384a = i10;
        switch (i10) {
            case 1:
                this.f5385b = new ArrayList();
                break;
            case 2:
                this.f5385b = new ArrayList();
                break;
            case 3:
                this.f5385b = new ArrayList();
                break;
            case 4:
                this.f5385b = new ArrayList();
                break;
            case 5:
                this.f5385b = new ArrayList();
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            default:
                this.f5385b = new ArrayList(32);
                break;
            case 7:
                this.f5385b = new ArrayList();
                break;
            case 11:
                break;
            case 12:
                this.f5385b = new ArrayList();
                break;
            case 13:
                this.f5385b = new ArrayList();
                break;
        }
    }
}
