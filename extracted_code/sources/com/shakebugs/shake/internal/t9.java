package com.shakebugs.shake.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.shakebugs.shake.R;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class t9 extends AbstractC2791t {

    /* renamed from: c, reason: collision with root package name */
    private final int f41214c;

    /* renamed from: d, reason: collision with root package name */
    private final List f41215d;

    /* renamed from: e, reason: collision with root package name */
    private Function2 f41216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(int i10, List items) {
        super(null, 1, null);
        Intrinsics.d(items, "items");
        this.f41214c = i10;
        this.f41215d = items;
    }

    public final void a(Function2 function2) {
        this.f41216e = function2;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2791t
    public View a(LayoutInflater inflater) {
        Intrinsics.d(inflater, "inflater");
        View inflate = inflater.inflate(R.layout.shake_sdk_bottom_sheet_dialog_toggle, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.shake_sdk_dialog_title)).setText(this.f41214c);
        u9 u9Var = new u9();
        u9Var.a(this.f41216e);
        u9Var.a(this.f41215d);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.shake_sdk_dialog_items);
        inflate.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(u9Var);
        return inflate;
    }
}
