package a4;

import F2.InterfaceC0374g;
import Gl.A;
import Gl.B;
import Gl.z;
import Ig.C0520f;
import Ig.M;
import Km.f;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.InterfaceC1272f;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import bl.d;
import bl.g;
import c3.j0;
import ci.EnumC1623f0;
import ci.EnumC1645q0;
import ci.EnumC1650t0;
import ci.EnumC1654v0;
import com.checkout.components.core.network.adapter.DeclineReasonAdapter;
import com.checkout.components.core.network.adapter.ErrorResponseAdapter;
import com.checkout.components.core.network.adapter.PaymentMethodNameAdapter;
import com.checkout.components.core.network.adapter.PaymentStatusAdapter;
import com.checkout.components.core.network.model.response.PayPaymentSessionResponse$ActionRequired;
import com.checkout.components.core.network.model.response.PayPaymentSessionResponse$Approved;
import com.checkout.components.core.network.model.response.PayPaymentSessionResponse$Declined;
import com.checkout.components.core.network.model.response.PaymentAction$Redirect;
import com.checkout.components.core.network.model.response.PaymentAction$ThreeDS;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.PinConfig;
import com.talabat.R;
import ec.r;
import ec.s;
import ec.u;
import hd.F;
import hd.J;
import hd.l0;
import im.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l8.e;
import lc.C4151b;
import lc.i;
import q.k;
import q.v;
import q9.C4651b;
import rh.InterfaceC4723b;
import z2.C5396w;
import z2.C5397x;

/* renamed from: a4.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1123a implements v, InterfaceC1272f, Zi.a, g, InterfaceC4723b {

    /* renamed from: b, reason: collision with root package name */
    public static C1123a f19795b;

    /* renamed from: c, reason: collision with root package name */
    public static C1123a f19796c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19797a;

    public /* synthetic */ C1123a(int i10) {
        this.f19797a = i10;
    }

    public static C4151b g(PinConfig pinConfig) {
        try {
            s sVar = (s) ((u) Preconditions.checkNotNull(c.f47273g, "IBitmapDescriptorFactory is not initialized"));
            Parcel H02 = sVar.H0();
            r.c(H02, pinConfig);
            Parcel G02 = sVar.G0(8, H02);
            Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
            G02.recycle();
            return new C4151b(G03);
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    public static EnumC1623f0 h(int i10) {
        for (EnumC1623f0 enumC1623f0 : EnumC1623f0.values()) {
            if (enumC1623f0.f23905a == i10) {
                return enumC1623f0;
            }
        }
        return null;
    }

    public static EnumC1645q0 i(int i10) {
        for (EnumC1645q0 enumC1645q0 : EnumC1645q0.values()) {
            if (enumC1645q0.f24012a == i10) {
                return enumC1645q0;
            }
        }
        return null;
    }

    public static EnumC1650t0 j(int i10) {
        for (EnumC1650t0 enumC1650t0 : EnumC1650t0.values()) {
            if (enumC1650t0.f24030a == i10) {
                return enumC1650t0;
            }
        }
        return null;
    }

    public static EnumC1654v0 k(int i10) {
        for (EnumC1654v0 enumC1654v0 : EnumC1654v0.values()) {
            if (enumC1654v0.f24053a == i10) {
                return enumC1654v0;
            }
        }
        return null;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1272f
    public byte[] a(int i10, int i11, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i10, i11 + i10);
    }

    @Override // Zi.a
    public void accept(Object obj) {
    }

    @Override // bl.g
    public d b() {
        return null;
    }

    @Override // q.v
    public void c(k kVar, boolean z5) {
    }

    public f d() {
        return new f(null, null, null, null, null, 7);
    }

    public j0 e(C5397x c5397x) {
        new ArrayList(1);
        new HashSet(1);
        new CopyOnWriteArrayList();
        new CopyOnWriteArrayList();
        F f6 = J.f46228b;
        l0 l0Var = l0.f46302e;
        List list = Collections.EMPTY_LIST;
        l0 l0Var2 = l0.f46302e;
        C5396w c5396w = C5396w.f58970a;
        Uri uri = Uri.EMPTY;
        c5397x.getClass();
        throw null;
    }

    @Override // q.v
    public boolean f(k kVar) {
        return false;
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f19797a) {
            case 17:
                z zVar = new z();
                zVar.a(new B8.a(2));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                zVar.b(30L, timeUnit);
                zVar.d(30L, timeUnit);
                zVar.e(50L, timeUnit);
                zVar.c(CollectionsKt.f0(B.HTTP_1_1));
                return new A(zVar);
            case 18:
                Ul.b bVar = new Ul.b();
                bVar.f16413c = 1;
                return bVar;
            case 19:
                Ig.J j10 = new Ig.J(0);
                j10.c(new j8.b());
                j10.c(new C0520f(7));
                j10.d(new DeclineReasonAdapter());
                j10.d(new PaymentStatusAdapter());
                j10.d(new PaymentMethodNameAdapter());
                j10.d(new ErrorResponseAdapter());
                List list = Collections.EMPTY_LIST;
                e[] eVarArr = e.f51346b;
                if (list.contains("Action Required")) {
                    throw new IllegalArgumentException("Labels must be unique.");
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add("Action Required");
                ArrayList arrayList2 = new ArrayList(list);
                arrayList2.add(PayPaymentSessionResponse$ActionRequired.class);
                j10.c(new Jg.a(l8.b.class, "status", arrayList, arrayList2).b("Approved", PayPaymentSessionResponse$Approved.class).b("Declined", PayPaymentSessionResponse$Declined.class));
                l8.d[] dVarArr = l8.d.f51345a;
                if (list.contains("redirect")) {
                    throw new IllegalArgumentException("Labels must be unique.");
                }
                ArrayList arrayList3 = new ArrayList(list);
                arrayList3.add("redirect");
                ArrayList arrayList4 = new ArrayList(list);
                arrayList4.add(PaymentAction$Redirect.class);
                j10.c(new Jg.a(l8.c.class, "type", arrayList3, arrayList4).b("3ds", PaymentAction$ThreeDS.class));
                j10.c(new C0520f(6));
                return new M(j10);
            default:
                C4651b c4651b = (C4651b) C4651b.f54314a.getValue();
                if (c4651b != null) {
                    return c4651b;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public CharSequence l(Preference preference) {
        switch (this.f19797a) {
            case 0:
                EditTextPreference editTextPreference = (EditTextPreference) preference;
                if (TextUtils.isEmpty(null)) {
                    return editTextPreference.f21902a.getString(R.string.not_set);
                }
                return null;
            default:
                ListPreference listPreference = (ListPreference) preference;
                if (TextUtils.isEmpty(null)) {
                    return listPreference.f21902a.getString(R.string.not_set);
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f19797a) {
            case 9:
                return "EmptyAction";
            case 10:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    public C1123a(InterfaceC0374g interfaceC0374g) {
        this.f19797a = 14;
        interfaceC0374g.getClass();
    }

    public C1123a(CharSequence input, String error) {
        this.f19797a = 11;
        Intrinsics.d(error, "error");
        Intrinsics.d(input, "input");
    }
}
