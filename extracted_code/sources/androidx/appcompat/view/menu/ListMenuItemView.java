package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.internal.i;
import com.talabat.R;
import k.AbstractC3997a;
import q.m;
import q.x;

/* loaded from: classes3.dex */
public class ListMenuItemView extends LinearLayout implements x, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a, reason: collision with root package name */
    public m f20227a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f20228b;

    /* renamed from: c, reason: collision with root package name */
    public RadioButton f20229c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f20230d;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f20231e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f20232f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f20233g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f20234h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f20235i;

    /* renamed from: j, reason: collision with root package name */
    public final Drawable f20236j;

    /* renamed from: k, reason: collision with root package name */
    public final int f20237k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f20238l;
    public boolean m;
    public final Drawable n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f20239o;

    /* renamed from: p, reason: collision with root package name */
    public LayoutInflater f20240p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f20241q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i J10 = i.J(getContext(), attributeSet, AbstractC3997a.f50295r, R.attr.listMenuViewStyle);
        this.f20236j = J10.z(5);
        TypedArray typedArray = (TypedArray) J10.f28678c;
        this.f20237k = typedArray.getResourceId(1, -1);
        this.m = typedArray.getBoolean(7, false);
        this.f20238l = context;
        this.n = J10.z(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f20239o = obtainStyledAttributes.hasValue(0);
        J10.K();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f20240p == null) {
            this.f20240p = LayoutInflater.from(getContext());
        }
        return this.f20240p;
    }

    private void setSubMenuArrowVisible(boolean z5) {
        ImageView imageView = this.f20233g;
        if (imageView != null) {
            imageView.setVisibility(z5 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f20234h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f20234h.getLayoutParams();
        rect.top = this.f20234h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    @Override // q.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(q.m r11) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.d(q.m):void");
    }

    @Override // q.x
    public m getItemData() {
        return this.f20227a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f20236j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f20230d = textView;
        int i10 = this.f20237k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f20238l, i10);
        }
        this.f20232f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f20233g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.n);
        }
        this.f20234h = (ImageView) findViewById(R.id.group_divider);
        this.f20235i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f20228b != null && this.m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f20228b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z5) {
        CompoundButton compoundButton;
        View view;
        if (!z5 && this.f20229c == null && this.f20231e == null) {
            return;
        }
        if ((this.f20227a.f54190x & 4) != 0) {
            if (this.f20229c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f20229c = radioButton;
                LinearLayout linearLayout = this.f20235i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f20229c;
            view = this.f20231e;
        } else {
            if (this.f20231e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f20231e = checkBox;
                LinearLayout linearLayout2 = this.f20235i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f20231e;
            view = this.f20229c;
        }
        if (z5) {
            compoundButton.setChecked(this.f20227a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f20231e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f20229c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z5) {
        CompoundButton compoundButton;
        if ((this.f20227a.f54190x & 4) != 0) {
            if (this.f20229c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f20229c = radioButton;
                LinearLayout linearLayout = this.f20235i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f20229c;
        } else {
            if (this.f20231e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f20231e = checkBox;
                LinearLayout linearLayout2 = this.f20235i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f20231e;
        }
        compoundButton.setChecked(z5);
    }

    public void setForceShowIcon(boolean z5) {
        this.f20241q = z5;
        this.m = z5;
    }

    public void setGroupDividerEnabled(boolean z5) {
        ImageView imageView = this.f20234h;
        if (imageView != null) {
            imageView.setVisibility((this.f20239o || !z5) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z5 = this.f20227a.n.f54158s || this.f20241q;
        if (z5 || this.m) {
            ImageView imageView = this.f20228b;
            if (imageView == null && drawable == null && !this.m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f20228b = imageView2;
                LinearLayout linearLayout = this.f20235i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.m) {
                this.f20228b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f20228b;
            if (!z5) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f20228b.getVisibility() != 0) {
                this.f20228b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f20230d.getVisibility() != 8) {
                this.f20230d.setVisibility(8);
            }
        } else {
            this.f20230d.setText(charSequence);
            if (this.f20230d.getVisibility() != 0) {
                this.f20230d.setVisibility(0);
            }
        }
    }
}
