package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f31279b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f31280c;

    public /* synthetic */ f(k kVar, r rVar, int i10) {
        this.f31278a = i10;
        this.f31280c = kVar;
        this.f31279b = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f31278a) {
            case 0:
                k kVar = this.f31280c;
                int findLastVisibleItemPosition = ((LinearLayoutManager) kVar.f31294K.getLayoutManager()).findLastVisibleItemPosition() - 1;
                if (findLastVisibleItemPosition >= 0) {
                    Calendar a2 = u.a(this.f31279b.f31335h.f31255a.f31264a);
                    a2.add(2, findLastVisibleItemPosition);
                    kVar.e0(new Month(a2));
                    break;
                }
                break;
            default:
                k kVar2 = this.f31280c;
                int findFirstVisibleItemPosition = ((LinearLayoutManager) kVar2.f31294K.getLayoutManager()).findFirstVisibleItemPosition() + 1;
                if (findFirstVisibleItemPosition < kVar2.f31294K.getAdapter().getItemCount()) {
                    Calendar a10 = u.a(this.f31279b.f31335h.f31255a.f31264a);
                    a10.add(2, findFirstVisibleItemPosition);
                    kVar2.e0(new Month(a10));
                    break;
                }
                break;
        }
    }
}
