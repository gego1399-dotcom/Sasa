package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.common.api.internal.RemoteCall;
import tc.C4874j;

/* loaded from: classes3.dex */
public final /* synthetic */ class J implements H, RemoteCall {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ J f29358a = new J();

    public static boolean a(int i10, int i11, byte[] bArr) {
        int i12;
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 < i11) {
            while (i10 < i11) {
                int i13 = i10 + 1;
                i12 = bArr[i10];
                if (i12 < 0) {
                    if (i12 >= -32) {
                        if (i12 >= -16) {
                            if (i13 < i11 - 2) {
                                int i14 = i10 + 2;
                                int i15 = bArr[i13];
                                if (i15 <= -65) {
                                    if ((((i15 + 112) + (i12 << 28)) >> 30) == 0) {
                                        int i16 = i10 + 3;
                                        if (bArr[i14] <= 65471) {
                                            i10 += 4;
                                            if (bArr[i16] > 65471) {
                                            }
                                        }
                                    }
                                }
                                i12 = -1;
                                break;
                            }
                            i12 = K0.a(i13, i11, bArr);
                            break;
                        }
                        if (i13 < i11 - 1) {
                            int i17 = i10 + 2;
                            char c2 = bArr[i13];
                            if (c2 <= 65471 && ((i12 != -32 || c2 >= 65440) && (i12 != -19 || c2 < 65440))) {
                                i10 += 3;
                                if (bArr[i17] > 65471) {
                                }
                            }
                            i12 = -1;
                            break;
                        }
                        i12 = K0.a(i13, i11, bArr);
                        break;
                    }
                    if (i13 >= i11) {
                        break;
                    }
                    if (i12 >= -62) {
                        i10 += 2;
                        if (bArr[i13] > 65471) {
                        }
                    }
                    i12 = -1;
                    break;
                }
                i10 = i13;
            }
        }
        i12 = 0;
        return i12 == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        BinderC2060h binderC2060h = new BinderC2060h(1, (C4874j) obj2);
        C2058g c2058g = (C2058g) ((C2054e) obj).getService();
        Parcel H02 = c2058g.H0();
        AbstractC2078q.d(H02, binderC2060h);
        c2058g.J0(3, H02);
    }

    @Override // com.google.android.gms.internal.auth.H
    public Object b() {
        throw new IllegalStateException();
    }
}
