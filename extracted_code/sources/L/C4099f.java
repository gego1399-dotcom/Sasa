package l;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.talabat.R;
import java.lang.ref.WeakReference;
import k.AbstractC3997a;

/* renamed from: l.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4099f {

    /* renamed from: A, reason: collision with root package name */
    public final int f51079A;

    /* renamed from: B, reason: collision with root package name */
    public final int f51080B;

    /* renamed from: C, reason: collision with root package name */
    public final int f51081C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f51082D;

    /* renamed from: E, reason: collision with root package name */
    public final Na.I f51083E;

    /* renamed from: a, reason: collision with root package name */
    public final Context f51085a;

    /* renamed from: b, reason: collision with root package name */
    public final DialogInterfaceC4101h f51086b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f51087c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f51088d;

    /* renamed from: e, reason: collision with root package name */
    public String f51089e;

    /* renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f51090f;

    /* renamed from: g, reason: collision with root package name */
    public View f51091g;

    /* renamed from: i, reason: collision with root package name */
    public Button f51093i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f51094j;

    /* renamed from: k, reason: collision with root package name */
    public Message f51095k;

    /* renamed from: l, reason: collision with root package name */
    public Button f51096l;
    public CharSequence m;
    public Message n;

    /* renamed from: o, reason: collision with root package name */
    public Button f51097o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f51098p;

    /* renamed from: q, reason: collision with root package name */
    public Message f51099q;

    /* renamed from: r, reason: collision with root package name */
    public NestedScrollView f51100r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f51101s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f51102t;
    public TextView u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f51103v;

    /* renamed from: w, reason: collision with root package name */
    public View f51104w;

    /* renamed from: x, reason: collision with root package name */
    public ListAdapter f51105x;

    /* renamed from: z, reason: collision with root package name */
    public final int f51107z;

    /* renamed from: h, reason: collision with root package name */
    public boolean f51092h = false;

    /* renamed from: y, reason: collision with root package name */
    public int f51106y = -1;

    /* renamed from: F, reason: collision with root package name */
    public final Dc.h f51084F = new Dc.h(5, this);

    public C4099f(Context context, DialogInterfaceC4101h dialogInterfaceC4101h, Window window) {
        this.f51085a = context;
        this.f51086b = dialogInterfaceC4101h;
        this.f51087c = window;
        Na.I i10 = new Na.I();
        i10.f10611b = new WeakReference(dialogInterfaceC4101h);
        this.f51083E = i10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC3997a.f50284e, R.attr.alertDialogStyle, 0);
        this.f51107z = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f51079A = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f51080B = obtainStyledAttributes.getResourceId(7, 0);
        this.f51081C = obtainStyledAttributes.getResourceId(3, 0);
        this.f51082D = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        dialogInterfaceC4101h.c().h(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message obtainMessage = onClickListener != null ? this.f51083E.obtainMessage(i10, onClickListener) : null;
        if (i10 == -3) {
            this.f51098p = charSequence;
            this.f51099q = obtainMessage;
        } else if (i10 == -2) {
            this.m = charSequence;
            this.n = obtainMessage;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f51094j = charSequence;
            this.f51095k = obtainMessage;
        }
    }
}
