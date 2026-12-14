package l;

import R1.W;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.B0;
import androidx.core.widget.NestedScrollView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.WeakHashMap;

/* renamed from: l.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class DialogInterfaceC4101h extends AbstractDialogC4084C implements DialogInterface {

    /* renamed from: g, reason: collision with root package name */
    public final C4099f f51110g;

    public DialogInterfaceC4101h(ContextThemeWrapper contextThemeWrapper, int i10) {
        super(contextThemeWrapper, e(contextThemeWrapper, i10));
        this.f51110g = new C4099f(getContext(), this, getWindow());
    }

    public static int e(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // l.AbstractDialogC4084C, e.p, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i10;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        C4099f c4099f = this.f51110g;
        c4099f.f51086b.setContentView(c4099f.f51107z);
        Context context = c4099f.f51085a;
        Window window = c4099f.f51087c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view = c4099f.f51091g;
        if (view == null) {
            view = null;
        }
        boolean z5 = view != null;
        if (!z5 || !C4099f.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z5) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c4099f.f51092h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c4099f.f51090f != null) {
                ((LinearLayout.LayoutParams) ((B0) viewGroup.getLayoutParams())).weight = BitmapDescriptorFactory.HUE_RED;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup b7 = C4099f.b(findViewById6, findViewById3);
        ViewGroup b8 = C4099f.b(findViewById7, findViewById4);
        ViewGroup b10 = C4099f.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c4099f.f51100r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c4099f.f51100r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b8.findViewById(android.R.id.message);
        c4099f.f51103v = textView;
        if (textView != null) {
            String str = c4099f.f51089e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                c4099f.f51100r.removeView(c4099f.f51103v);
                if (c4099f.f51090f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c4099f.f51100r.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(c4099f.f51100r);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(c4099f.f51090f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    b8.setVisibility(8);
                }
            }
        }
        Button button = (Button) b10.findViewById(android.R.id.button1);
        c4099f.f51093i = button;
        Dc.h hVar = c4099f.f51084F;
        button.setOnClickListener(hVar);
        if (TextUtils.isEmpty(c4099f.f51094j)) {
            c4099f.f51093i.setVisibility(8);
            i10 = 0;
        } else {
            c4099f.f51093i.setText(c4099f.f51094j);
            c4099f.f51093i.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) b10.findViewById(android.R.id.button2);
        c4099f.f51096l = button2;
        button2.setOnClickListener(hVar);
        if (TextUtils.isEmpty(c4099f.m)) {
            c4099f.f51096l.setVisibility(8);
        } else {
            c4099f.f51096l.setText(c4099f.m);
            c4099f.f51096l.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) b10.findViewById(android.R.id.button3);
        c4099f.f51097o = button3;
        button3.setOnClickListener(hVar);
        if (TextUtils.isEmpty(c4099f.f51098p)) {
            c4099f.f51097o.setVisibility(8);
        } else {
            c4099f.f51097o.setText(c4099f.f51098p);
            c4099f.f51097o.setVisibility(0);
            i10 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i10 == 1) {
                Button button4 = c4099f.f51093i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i10 == 2) {
                Button button5 = c4099f.f51096l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i10 == 4) {
                Button button6 = c4099f.f51097o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i10 == 0) {
            b10.setVisibility(8);
        }
        if (c4099f.f51104w != null) {
            b7.addView(c4099f.f51104w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c4099f.f51102t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c4099f.f51088d) || !c4099f.f51082D) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c4099f.f51102t.setVisibility(8);
                b7.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c4099f.u = textView2;
                textView2.setText(c4099f.f51088d);
                Drawable drawable = c4099f.f51101s;
                if (drawable != null) {
                    c4099f.f51102t.setImageDrawable(drawable);
                } else {
                    c4099f.u.setPadding(c4099f.f51102t.getPaddingLeft(), c4099f.f51102t.getPaddingTop(), c4099f.f51102t.getPaddingRight(), c4099f.f51102t.getPaddingBottom());
                    c4099f.f51102t.setVisibility(8);
                }
            }
        }
        boolean z6 = viewGroup.getVisibility() != 8;
        int i11 = (b7 == null || b7.getVisibility() == 8) ? 0 : 1;
        boolean z10 = b10.getVisibility() != 8;
        if (!z10 && (findViewById = b8.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById.setVisibility(0);
        }
        if (i11 != 0) {
            NestedScrollView nestedScrollView2 = c4099f.f51100r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View findViewById9 = (c4099f.f51089e == null && c4099f.f51090f == null) ? null : b7.findViewById(R.id.titleDividerNoCustom);
            if (findViewById9 != null) {
                findViewById9.setVisibility(0);
            }
        } else {
            View findViewById10 = b8.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c4099f.f51090f;
        if (alertController$RecycleListView != null && (!z10 || i11 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i11 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f20212a, alertController$RecycleListView.getPaddingRight(), z10 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f20213b);
        }
        if (!z6) {
            View view2 = c4099f.f51090f;
            if (view2 == null) {
                view2 = c4099f.f51100r;
            }
            if (view2 != null) {
                int i12 = z10 ? 2 : 0;
                View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = W.f13115a;
                view2.setScrollIndicators(i11 | i12, 3);
                if (findViewById11 != null) {
                    b8.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    b8.removeView(findViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c4099f.f51090f;
        if (alertController$RecycleListView2 == null || (listAdapter = c4099f.f51105x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i13 = c4099f.f51106y;
        if (i13 > -1) {
            alertController$RecycleListView2.setItemChecked(i13, true);
            alertController$RecycleListView2.setSelection(i13);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f51110g.f51100r;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyDown(i10, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f51110g.f51100r;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyUp(i10, keyEvent);
        }
        return true;
    }

    @Override // l.AbstractDialogC4084C, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C4099f c4099f = this.f51110g;
        c4099f.f51088d = charSequence;
        TextView textView = c4099f.u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
