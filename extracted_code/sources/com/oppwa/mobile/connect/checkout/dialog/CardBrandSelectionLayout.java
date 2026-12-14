package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public class CardBrandSelectionLayout extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private final RecyclerView f38850a;

    /* renamed from: b, reason: collision with root package name */
    private Listener f38851b;

    /* renamed from: c, reason: collision with root package name */
    private String[] f38852c;

    /* renamed from: d, reason: collision with root package name */
    private C2695e f38853d;

    /* renamed from: e, reason: collision with root package name */
    private String f38854e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f38855f;

    public interface Listener {
        void onCardBrandSelected(String str);
    }

    public static class b extends View.BaseSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        String f38856a;

        /* renamed from: b, reason: collision with root package name */
        String[] f38857b;

        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f38856a);
            parcel.writeStringArray(this.f38857b);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        private b(Parcel parcel) {
            super(parcel);
            this.f38856a = parcel.readString();
            this.f38857b = parcel.createStringArray();
        }
    }

    public CardBrandSelectionLayout(Context context) {
        this(context, null);
    }

    public String[] getCardBrands() {
        return this.f38852c;
    }

    public void hide() {
        hide(true);
    }

    public boolean isVisible() {
        return this.f38855f;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        String str = bVar.f38856a;
        this.f38854e = str;
        String[] strArr = bVar.f38857b;
        this.f38852c = strArr;
        if (strArr != null) {
            setCardBrands(strArr, str);
            Listener listener = this.f38851b;
            if (listener != null) {
                listener.onCardBrandSelected(this.f38854e);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f38856a = this.f38854e;
        bVar.f38857b = this.f38852c;
        return bVar;
    }

    public void setCardBrands(String[] strArr, String str) {
        this.f38854e = str;
        C2695e c2695e = (C2695e) this.f38850a.getAdapter();
        this.f38853d = c2695e;
        if (c2695e == null) {
            C2695e a2 = a(strArr);
            this.f38853d = a2;
            this.f38850a.setAdapter(a2);
        } else {
            c2695e.a(strArr);
        }
        this.f38853d.a(str);
        this.f38853d.notifyDataSetChanged();
        this.f38852c = strArr;
    }

    public void setListener(Listener listener) {
        this.f38851b = listener;
    }

    public void setSelectedBrand(String str) {
        this.f38854e = str;
        this.f38853d.a(str);
    }

    public void show() {
        String[] strArr;
        if (this.f38855f || (strArr = this.f38852c) == null || strArr.length == 0) {
            return;
        }
        if (strArr.length == 1 && TextUtils.equals(strArr[0], this.f38854e)) {
            return;
        }
        int height = getHeight();
        int dimension = (int) getResources().getDimension(R.dimen.card_brand_selection_layout_height);
        setVisibility(4);
        C2692b.a(this, height, dimension);
        this.f38855f = true;
        new Handler(Looper.getMainLooper()).postDelayed(new q0(1, this), 200L);
    }

    public void updateCardBrands(String str) {
        if (this.f38853d != null) {
            int i10 = 0;
            for (String str2 : this.f38852c) {
                if (str2.equals(str)) {
                    this.f38853d.notifyItemChanged(i10);
                }
                i10++;
            }
        }
    }

    public CardBrandSelectionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f38855f = false;
        LayoutInflater.from(context).inflate(R.layout.opp_layout_card_brand_selection, (ViewGroup) this, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.card_brands_recycler_view);
        this.f38850a = recyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        if (this.f38850a.getAdapter() != null) {
            setVisibility(0);
            C2692b.b(getContext(), this);
            this.f38850a.getAdapter().notifyDataSetChanged();
        }
    }

    public void hide(boolean z5) {
        int height = getHeight();
        if (!this.f38855f || height == 0) {
            this.f38855f = false;
            return;
        }
        this.f38855f = false;
        if (z5) {
            C2692b.a(getContext(), this);
            new Handler(Looper.getMainLooper()).postDelayed(new H1.j(height, 4, this), 200L);
        } else {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = 0;
            setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i10) {
        setVisibility(4);
        C2692b.a(this, i10, 0);
    }

    public CardBrandSelectionLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet);
    }

    private C2695e a(String[] strArr) {
        C2695e c2695e = new C2695e(getContext(), strArr);
        c2695e.a(new H(this));
        return c2695e;
    }

    public CardBrandSelectionLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        this.f38854e = str;
        Listener listener = this.f38851b;
        if (listener != null) {
            listener.onCardBrandSelected(str);
        }
    }
}
