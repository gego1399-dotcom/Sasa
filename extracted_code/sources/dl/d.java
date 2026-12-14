package Dl;

import B9.g;
import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3595a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f3596b;

    public d(g gVar, ArrayList arrayList) {
        this.f3596b = gVar;
        this.f3595a = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f3596b.g((String) this.f3595a.get(i10));
        dialogInterface.dismiss();
    }
}
