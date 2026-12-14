package androidx.appcompat.widget;

import R1.C0749c;
import R1.C0753e;
import R1.C0757g;
import R1.InterfaceC0751d;
import R1.InterfaceC0780y;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.talabat.R;
import dc.C2912h0;
import j2.C3911i;

/* renamed from: androidx.appcompat.widget.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1259w extends EditText implements InterfaceC0780y {
    private final C1261x mAppCompatEmojiEditTextHelper;
    private final C1251s mBackgroundTintHelper;
    private final W1.g mDefaultOnReceiveContentListener;
    private C1257v mSuperCaller;
    private final V mTextClassifierHelper;
    private final C1217a0 mTextHelper;

    public C1259w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    private C1257v getSuperCaller() {
        if (this.mSuperCaller == null) {
            this.mSuperCaller = new C1257v(this);
        }
        return this.mSuperCaller;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.a();
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return Cm.l.L(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            return c1251s.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            return c1251s.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        V v10;
        if (Build.VERSION.SDK_INT >= 28 || (v10 = this.mTextClassifierHelper) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = v10.f20453b;
        return textClassifier == null ? U.a(v10.f20452a) : textClassifier;
    }

    public void initEmojiKeyListener(C1261x c1261x) {
        KeyListener keyListener = getKeyListener();
        c1261x.getClass();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener a2 = c1261x.a(keyListener);
        if (a2 == keyListener) {
            return;
        }
        super.setKeyListener(a2);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    public boolean isEmojiCompatEnabled() {
        return ((C3911i) ((C2912h0) this.mAppCompatEmojiEditTextHelper.f20615b.f47495b).f42120c).f49765c;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] f6;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 && onCreateInputConnection != null) {
            Hf.c.R(editorInfo, getText());
        }
        Ol.d.F(onCreateInputConnection, editorInfo, this);
        if (onCreateInputConnection != null && i10 <= 30 && (f6 = R1.W.f(this)) != null) {
            editorInfo.contentMimeTypes = f6;
            onCreateInputConnection = new T1.b(onCreateInputConnection, new Ch.d(26, this));
        }
        return this.mAppCompatEmojiEditTextHelper.c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean z5 = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && R1.W.f(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z5 = G.a(dragEvent, this, activity);
            }
        }
        if (z5) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // R1.InterfaceC0780y
    public C0757g onReceiveContent(C0757g c0757g) {
        this.mDefaultOnReceiveContentListener.getClass();
        return W1.g.a(this, c0757g);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        InterfaceC0751d interfaceC0751d;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31 || R1.W.f(this) == null || !(i10 == 16908322 || i10 == 16908337)) {
            return super.onTextContextMenuItem(i10);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i11 >= 31) {
                interfaceC0751d = new C0749c(primaryClip, 1);
            } else {
                C0753e c0753e = new C0753e();
                c0753e.f13139b = primaryClip;
                c0753e.f13140c = 1;
                interfaceC0751d = c0753e;
            }
            interfaceC0751d.e(i10 == 16908322 ? 0 : 1);
            R1.W.h(this, interfaceC0751d.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.f(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(Cm.l.M(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        this.mAppCompatEmojiEditTextHelper.d(z5);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.mAppCompatEmojiEditTextHelper.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.k(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.l(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.g(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        V v10;
        if (Build.VERSION.SDK_INT >= 28 || (v10 = this.mTextClassifierHelper) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            v10.f20453b = textClassifier;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1259w(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Y0.a(context);
        X0.a(this, getContext());
        C1251s c1251s = new C1251s(this);
        this.mBackgroundTintHelper = c1251s;
        c1251s.d(attributeSet, i10);
        C1217a0 c1217a0 = new C1217a0(this);
        this.mTextHelper = c1217a0;
        c1217a0.f(attributeSet, i10);
        c1217a0.b();
        V v10 = new V();
        v10.f20452a = this;
        this.mTextClassifierHelper = v10;
        this.mDefaultOnReceiveContentListener = new W1.g();
        C1261x c1261x = new C1261x(this);
        this.mAppCompatEmojiEditTextHelper = c1261x;
        c1261x.b(attributeSet, i10);
        initEmojiKeyListener(c1261x);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
