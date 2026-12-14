package Dc;

import A.B;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.CheckedTextView;
import androidx.media3.ui.TrackSelectionView;
import com.google.android.gms.common.GoogleApiAvailability;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import hd.J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l.C4097d;
import l.C4099f;
import l.C4100g;
import l.DialogInterfaceC4101h;
import z2.S;
import z2.T;
import z2.X;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3508a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3509b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f3508a = i10;
        this.f3509b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v59 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ?? r22;
        boolean z5;
        boolean z6;
        LinkedHashMap linkedHashMap;
        Activity activity;
        String str;
        Message message;
        Message message2;
        Message message3;
        switch (this.f3508a) {
            case 0:
                m mVar = (m) this.f3509b;
                if (mVar.f3522k && mVar.isShowing()) {
                    if (!mVar.m) {
                        TypedArray obtainStyledAttributes = mVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        mVar.f3523l = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                        mVar.m = true;
                    }
                    if (mVar.f3523l) {
                        mVar.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                Dl.b bVar = (Dl.b) this.f3509b;
                Cl.a aVar = bVar.f3582a;
                if (aVar == null) {
                    try {
                        throw new Bl.a("Checkout failed. You need to set a BenefitInAppButtonListener for the button");
                    } catch (Bl.a e10) {
                        e10.printStackTrace();
                        return;
                    }
                }
                Dl.c.m = null;
                Og.b bVar2 = (Og.b) aVar;
                Og.c cVar = bVar2.f11427a;
                cVar.f11444f.add(Og.d.f11446b);
                Activity activity2 = cVar.f11442d;
                if (activity2 == null) {
                    Intrinsics.k("activity");
                    throw null;
                }
                String str2 = bVar2.f11428b;
                String str3 = bVar2.f11429c;
                String str4 = bVar2.f11430d;
                String str5 = bVar2.f11431e;
                String str6 = bVar2.f11432f;
                String str7 = bVar2.f11433g;
                String str8 = bVar2.f11434h;
                String str9 = bVar2.f11435i;
                String str10 = bVar2.f11436j;
                String str11 = bVar2.f11437k;
                Og.a aVar2 = new Og.a(cVar, bVar2.f11438l);
                Dl.c cVar2 = new Dl.c();
                cVar2.f3583a = activity2;
                cVar2.f3584b = str2;
                cVar2.f3585c = str4;
                cVar2.f3586d = str5;
                cVar2.f3587e = str6;
                cVar2.f3588f = str7;
                cVar2.f3589g = str8;
                cVar2.f3590h = str9;
                cVar2.f3591i = str10;
                cVar2.f3592j = str11;
                cVar2.f3594l = aVar2;
                cVar2.f3593k = str3;
                Dl.c.m = cVar2;
                if (str2 == null || str4 == null || str6 == null || str6.isEmpty() || str7 == null || str7.isEmpty() || str8 == null || str8.isEmpty() || str9 == null || str9.isEmpty() || str11 == null || str11.isEmpty() || str10 == null || str10.isEmpty() || str2.isEmpty() || str3 == null || str3.isEmpty() || str5 == null || str5.isEmpty() || !Dl.f.f3597a.containsKey(str8)) {
                    Og.b bVar3 = (Og.b) bVar.f3582a;
                    Og.c cVar3 = bVar3.f11427a;
                    cVar3.f11444f.add(Og.d.f11448d);
                    bVar3.f11438l.error("benefitPayException", "Button Failed to Initialize", cVar3.a());
                    return;
                }
                if (Dl.b.f3581b) {
                    return;
                }
                Dl.b.f3581b = true;
                Dl.c cVar4 = Dl.c.m;
                B9.g gVar = new B9.g((Activity) cVar4.f3583a, (String) cVar4.f3584b, (String) cVar4.f3585c, (String) cVar4.f3586d, (String) cVar4.f3593k, (String) cVar4.f3587e, (String) cVar4.f3589g);
                String str12 = (String) cVar4.f3585c;
                String str13 = (String) cVar4.f3587e;
                String str14 = (String) cVar4.f3588f;
                String str15 = (String) cVar4.f3589g;
                String str16 = (String) cVar4.f3590h;
                String str17 = (String) cVar4.f3591i;
                String str18 = (String) cVar4.f3592j;
                String str19 = (String) cVar4.f3593k;
                String str20 = (String) cVar4.f3584b;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) gVar.f1736j;
                Activity activity3 = (Activity) gVar.f1728b;
                El.b bVar4 = new El.b();
                bVar4.f4313a = new ArrayList();
                gVar.f1729c = bVar4;
                bVar4.a(new Fl.b("Payload Information Indicator", HiAnalyticsConstant.KeyAndValue.NUMBER_01, "02", "00"));
                ((El.b) gVar.f1729c).a(new Fl.b("Point Of Indication Method", "12", "02", HiAnalyticsConstant.KeyAndValue.NUMBER_01));
                ((El.b) gVar.f1729c).a(new Fl.b("Merchant Identifier Master Card", str12, String.valueOf(str12.length()), "05"));
                ((El.b) gVar.f1729c).a(new Fl.b("Merchant Category Code", str16, "04", "52"));
                ((El.b) gVar.f1729c).a(new Fl.b("MpqrObject Currency Code", str15, "03", "53"));
                ((El.b) gVar.f1729c).a(new Fl.b("MpqrObject Amount", String.valueOf(str13), String.valueOf(str13).length() + "", "54"));
                ((El.b) gVar.f1729c).a(new Fl.b("Country Code", str14, "02", "58"));
                ((El.b) gVar.f1729c).a(new Fl.b("Merchant ", str17, String.valueOf(str17.length()), "59"));
                ((El.b) gVar.f1729c).a(new Fl.b("Merchant City", str18, String.valueOf(str18.length()), "60"));
                Fl.a aVar3 = new Fl.a("Additional Data Field", "", "00", "62");
                aVar3.f5268e = new ArrayList();
                aVar3.a("05", str19);
                aVar3.a("07", str20);
                ((El.b) gVar.f1729c).a(aVar3);
                Fl.b bVar5 = new Fl.b("Mastercard Template", "", "00", "49");
                ArrayList arrayList = new ArrayList();
                String str21 = str12.length() + "";
                if (str21.length() < 2) {
                    str21 = "0".concat(str21);
                }
                arrayList.add(new String[]{HiAnalyticsConstant.KeyAndValue.NUMBER_01, str21, str12});
                StringBuilder sb2 = new StringBuilder();
                B.z(sb2, bVar5.f4310b, HiAnalyticsConstant.KeyAndValue.NUMBER_01, str21, "");
                sb2.append(str12);
                bVar5.f4310b = sb2.toString();
                String str22 = bVar5.f4310b.length() + "";
                if (str22.length() < 2) {
                    str22 = "0".concat(str22);
                }
                bVar5.f4312d = str22;
                ((El.b) gVar.f1729c).a(bVar5);
                El.b bVar6 = (El.b) gVar.f1729c;
                ArrayList arrayList2 = bVar6.f4313a;
                Collections.sort(arrayList2, new C1.g(3));
                Iterator it = arrayList2.iterator();
                String str23 = "";
                while (it.hasNext()) {
                    El.a aVar4 = (El.a) it.next();
                    if (!aVar4.f4311c.equals("63")) {
                        StringBuilder m = j0.f.m(str23);
                        m.append(aVar4.f4311c);
                        m.append(aVar4.f4312d);
                        m.append(aVar4.f4310b);
                        str23 = m.toString();
                    }
                }
                bVar6.f4314b = str23;
                byte[] bytes = (str23 + "6304").getBytes();
                int i10 = 65535;
                for (int i11 = 0; i11 < bytes.length; i11++) {
                    int i12 = (((i10 << 8) | (i10 >>> 8)) & 65535) ^ (bytes[i11] & 255);
                    int i13 = i12 ^ ((i12 & 255) >> 4);
                    int i14 = i13 ^ ((i13 << 12) & 65535);
                    i10 = i14 ^ (((i14 & 255) << 5) & 65535);
                }
                String h6 = j0.f.h(String.format("%08X", Integer.valueOf(i10 & 65535)).substring(r0.length() - 4), "");
                String i15 = j0.f.i(str23, "6304", h6);
                arrayList2.add(new Fl.b("CRC", h6, "04", "63"));
                gVar.f1730d = i15;
                PackageManager packageManager = activity3.getPackageManager();
                try {
                    packageManager.getPackageInfo("mobi.foo.benefitdev", 0);
                    r22 = 1;
                } catch (PackageManager.NameNotFoundException unused) {
                    r22 = 0;
                }
                try {
                    packageManager.getPackageInfo("mobi.foo.benefittest", 0);
                    z5 = true;
                } catch (PackageManager.NameNotFoundException unused2) {
                    z5 = false;
                }
                try {
                    packageManager.getPackageInfo("mobi.foo.benefit", 0);
                    z6 = true;
                } catch (PackageManager.NameNotFoundException unused3) {
                    z6 = false;
                }
                if (r22 != 0) {
                    activity = activity3;
                    String string = activity.getString(com.talabat.R.string.dbenefitpay);
                    linkedHashMap = linkedHashMap2;
                    linkedHashMap.put("mobi.foo.benefitdev", string);
                    str = string;
                } else {
                    linkedHashMap = linkedHashMap2;
                    activity = activity3;
                    str = r22;
                }
                if (z5) {
                    linkedHashMap.put("mobi.foo.benefittest", activity.getString(com.talabat.R.string.tbenefitpay));
                }
                if (z6) {
                    linkedHashMap.put("mobi.foo.benefit", activity.getString(com.talabat.R.string.benefitpay));
                }
                if (linkedHashMap.size() > 1) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = linkedHashMap.values().iterator();
                    while (it2.hasNext()) {
                        arrayList3.add((String) it2.next());
                    }
                    ArrayAdapter arrayAdapter = new ArrayAdapter(activity, com.talabat.R.layout.item_alert_dialog, arrayList3);
                    C4100g c4100g = new C4100g(activity, com.talabat.R.style.MyAlertDialogTheme);
                    Dl.d dVar = new Dl.d(gVar, arrayList3);
                    C4097d c4097d = c4100g.f51108a;
                    c4097d.m = arrayAdapter;
                    c4097d.n = dVar;
                    c4097d.f51078q = 0;
                    c4097d.f51077p = true;
                    DialogInterfaceC4101h create = c4100g.create();
                    Window window = create.getWindow();
                    if (window != null) {
                        window.setLayout(-2, -2);
                    }
                    create.show();
                } else if (linkedHashMap.size() == 1) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = linkedHashMap.values().iterator();
                    while (it3.hasNext()) {
                        arrayList4.add((String) it3.next());
                    }
                    gVar.g((String) arrayList4.get(0));
                } else {
                    try {
                    } catch (Exception unused4) {
                        str = "android.intent.action.VIEW";
                    }
                    try {
                        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(activity.getApplicationContext()) == 0) {
                            String str24 = "android.intent.action.VIEW";
                            activity.startActivity(new Intent(str24, Uri.parse("https://play.google.com/store/apps/details?id=mobi.foo.benefit")));
                            str = str24;
                        } else {
                            String str25 = "android.intent.action.VIEW";
                            activity.startActivity(new Intent(str25, Uri.parse("https://appgallery.huawei.com/app/C102874009")));
                            str = str25;
                        }
                    } catch (Exception unused5) {
                        activity.startActivity(new Intent(str, Uri.parse("https://play.google.com/store/apps/details?id=mobi.foo.benefit")));
                        new Handler().postDelayed(new Dl.a(0), 5000L);
                        return;
                    }
                }
                new Handler().postDelayed(new Dl.a(0), 5000L);
                return;
            case 2:
                TrackSelectionView trackSelectionView = (TrackSelectionView) this.f3509b;
                HashMap hashMap = trackSelectionView.f21889g;
                boolean z10 = true;
                if (view == trackSelectionView.f21885c) {
                    trackSelectionView.f21894l = true;
                    hashMap.clear();
                } else if (view == trackSelectionView.f21886d) {
                    trackSelectionView.f21894l = false;
                    hashMap.clear();
                } else {
                    trackSelectionView.f21894l = false;
                    Object tag = view.getTag();
                    tag.getClass();
                    U3.l lVar = (U3.l) tag;
                    X x10 = lVar.f16071a;
                    S s6 = x10.f58856b;
                    int i16 = lVar.f16072b;
                    T t9 = (T) hashMap.get(s6);
                    if (t9 == null) {
                        if (!trackSelectionView.f21891i && !hashMap.isEmpty()) {
                            hashMap.clear();
                        }
                        hashMap.put(s6, new T(s6, J.H(Integer.valueOf(i16))));
                    } else {
                        ArrayList arrayList5 = new ArrayList(t9.f58813b);
                        boolean isChecked = ((CheckedTextView) view).isChecked();
                        boolean z11 = trackSelectionView.f21890h && x10.f58857c;
                        if (!z11 && (!trackSelectionView.f21891i || trackSelectionView.f21888f.size() <= 1)) {
                            z10 = false;
                        }
                        if (isChecked && z10) {
                            arrayList5.remove(Integer.valueOf(i16));
                            if (arrayList5.isEmpty()) {
                                hashMap.remove(s6);
                            } else {
                                hashMap.put(s6, new T(s6, arrayList5));
                            }
                        } else if (!isChecked) {
                            if (z11) {
                                arrayList5.add(Integer.valueOf(i16));
                                hashMap.put(s6, new T(s6, arrayList5));
                            } else {
                                hashMap.put(s6, new T(s6, J.H(Integer.valueOf(i16))));
                            }
                        }
                    }
                }
                trackSelectionView.a();
                return;
            case 3:
                com.google.android.material.datepicker.k kVar = (com.google.android.material.datepicker.k) this.f3509b;
                int i17 = kVar.f31291H;
                if (i17 == 2) {
                    kVar.f0(1);
                    return;
                } else {
                    if (i17 == 1) {
                        kVar.f0(2);
                        return;
                    }
                    return;
                }
            case 4:
                ((Function0) this.f3509b).invoke();
                return;
            default:
                C4099f c4099f = (C4099f) this.f3509b;
                Message obtain = (view != c4099f.f51093i || (message3 = c4099f.f51095k) == null) ? (view != c4099f.f51096l || (message2 = c4099f.n) == null) ? (view != c4099f.f51097o || (message = c4099f.f51099q) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
                if (obtain != null) {
                    obtain.sendToTarget();
                }
                c4099f.f51083E.obtainMessage(1, c4099f.f51086b).sendToTarget();
                return;
        }
    }
}
