package nc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;
import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzao;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzoo;
import com.google.android.gms.measurement.internal.zzpl;
import com.google.android.gms.measurement.internal.zzr;
import java.util.ArrayList;
import java.util.List;

/* renamed from: nc.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4353A extends AbstractC1600a implements InterfaceC4355C {
    public C4353A(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 2);
    }

    @Override // nc.InterfaceC4355C
    public final List A0(String str, String str2, zzr zzrVar) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        R2.b(I02, zzrVar);
        Parcel H02 = H0(16, I02);
        ArrayList createTypedArrayList = H02.createTypedArrayList(zzah.CREATOR);
        H02.recycle();
        return createTypedArrayList;
    }

    @Override // nc.InterfaceC4355C
    public final void D0(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        L0(20, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void K(zzpl zzplVar, zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzplVar);
        R2.b(I02, zzrVar);
        L0(2, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void N(zzr zzrVar, zzoo zzooVar, InterfaceC4359G interfaceC4359G) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        R2.b(I02, zzooVar);
        R2.c(I02, interfaceC4359G);
        L0(29, I02);
    }

    @Override // nc.InterfaceC4355C
    public final String R(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        Parcel H02 = H0(11, I02);
        String readString = H02.readString();
        H02.recycle();
        return readString;
    }

    @Override // nc.InterfaceC4355C
    public final ArrayList U(zzr zzrVar, boolean z5) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        I02.writeInt(z5 ? 1 : 0);
        Parcel H02 = H0(7, I02);
        ArrayList createTypedArrayList = H02.createTypedArrayList(zzpl.CREATOR);
        H02.recycle();
        return createTypedArrayList;
    }

    @Override // nc.InterfaceC4355C
    public final void b0(long j10, String str, String str2, String str3) {
        Parcel I02 = I0();
        I02.writeLong(j10);
        I02.writeString(str);
        I02.writeString(str2);
        I02.writeString(str3);
        L0(10, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void c0(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        L0(18, I02);
    }

    @Override // nc.InterfaceC4355C
    public final List g(String str, String str2, String str3, boolean z5) {
        Parcel I02 = I0();
        I02.writeString(null);
        I02.writeString(str2);
        I02.writeString(str3);
        ClassLoader classLoader = R2.f29946a;
        I02.writeInt(z5 ? 1 : 0);
        Parcel H02 = H0(15, I02);
        ArrayList createTypedArrayList = H02.createTypedArrayList(zzpl.CREATOR);
        H02.recycle();
        return createTypedArrayList;
    }

    @Override // nc.InterfaceC4355C
    public final void i(zzah zzahVar, zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzahVar);
        R2.b(I02, zzrVar);
        L0(12, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void k0(zzr zzrVar, zzaf zzafVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        R2.b(I02, zzafVar);
        L0(30, I02);
    }

    @Override // nc.InterfaceC4355C
    public final List l(String str, String str2, String str3) {
        Parcel I02 = I0();
        I02.writeString(null);
        I02.writeString(str2);
        I02.writeString(str3);
        Parcel H02 = H0(17, I02);
        ArrayList createTypedArrayList = H02.createTypedArrayList(zzah.CREATOR);
        H02.recycle();
        return createTypedArrayList;
    }

    @Override // nc.InterfaceC4355C
    public final byte[] n(zzbh zzbhVar, String str) {
        Parcel I02 = I0();
        R2.b(I02, zzbhVar);
        I02.writeString(str);
        Parcel H02 = H0(9, I02);
        byte[] createByteArray = H02.createByteArray();
        H02.recycle();
        return createByteArray;
    }

    @Override // nc.InterfaceC4355C
    public final zzao n0(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        Parcel H02 = H0(21, I02);
        zzao zzaoVar = (zzao) R2.a(H02, zzao.CREATOR);
        H02.recycle();
        return zzaoVar;
    }

    @Override // nc.InterfaceC4355C
    public final void o0(Bundle bundle, zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, bundle);
        R2.b(I02, zzrVar);
        L0(19, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void q(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        L0(25, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void q0(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        L0(4, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void u(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        L0(6, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void u0(zzr zzrVar, Bundle bundle, InterfaceC4357E interfaceC4357E) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        R2.b(I02, bundle);
        R2.c(I02, interfaceC4357E);
        L0(31, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void v0(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        L0(27, I02);
    }

    @Override // nc.InterfaceC4355C
    public final List w0(String str, String str2, boolean z5, zzr zzrVar) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        ClassLoader classLoader = R2.f29946a;
        I02.writeInt(z5 ? 1 : 0);
        R2.b(I02, zzrVar);
        Parcel H02 = H0(14, I02);
        ArrayList createTypedArrayList = H02.createTypedArrayList(zzpl.CREATOR);
        H02.recycle();
        return createTypedArrayList;
    }

    @Override // nc.InterfaceC4355C
    public final void y(zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzrVar);
        L0(26, I02);
    }

    @Override // nc.InterfaceC4355C
    public final void y0(zzbh zzbhVar, zzr zzrVar) {
        Parcel I02 = I0();
        R2.b(I02, zzbhVar);
        R2.b(I02, zzrVar);
        L0(1, I02);
    }
}
