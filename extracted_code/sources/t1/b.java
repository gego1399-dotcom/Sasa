package T1;

import Ch.d;
import P2.u;
import R1.C0749c;
import R1.C0753e;
import R1.InterfaceC0751d;
import R1.W;
import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.appcompat.widget.C1259w;

/* loaded from: classes3.dex */
public final class b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f15501a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InputConnection inputConnection, d dVar) {
        super(inputConnection, false);
        this.f15501a = dVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        Bundle bundle2;
        InterfaceC0751d interfaceC0751d;
        u uVar = inputContentInfo == null ? null : new u(13, new u(12, inputContentInfo));
        C1259w c1259w = (C1259w) this.f15501a.f2728b;
        if ((i10 & 1) != 0) {
            try {
                ((InputContentInfo) ((u) uVar.f12196b).f12196b).requestPermission();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((u) uVar.f12196b).f12196b;
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e10) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e10);
            }
        } else {
            bundle2 = bundle;
        }
        InputContentInfo inputContentInfo3 = (InputContentInfo) ((u) uVar.f12196b).f12196b;
        ClipData clipData = new ClipData(inputContentInfo3.getDescription(), new ClipData.Item(inputContentInfo3.getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC0751d = new C0749c(clipData, 2);
        } else {
            C0753e c0753e = new C0753e();
            c0753e.f13139b = clipData;
            c0753e.f13140c = 2;
            interfaceC0751d = c0753e;
        }
        interfaceC0751d.a(inputContentInfo3.getLinkUri());
        interfaceC0751d.setExtras(bundle2);
        if (W.h(c1259w, interfaceC0751d.build()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i10, bundle);
    }
}
