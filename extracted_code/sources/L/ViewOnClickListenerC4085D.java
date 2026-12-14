package l;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: l.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnClickListenerC4085D implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f51009a;

    /* renamed from: b, reason: collision with root package name */
    public final String f51010b;

    /* renamed from: c, reason: collision with root package name */
    public Method f51011c;

    /* renamed from: d, reason: collision with root package name */
    public Context f51012d;

    public ViewOnClickListenerC4085D(String str, View view) {
        this.f51009a = view;
        this.f51010b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f51011c == null) {
            View view2 = this.f51009a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f51010b;
                if (context == null) {
                    int id2 = view2.getId();
                    if (id2 == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id2) + "'";
                    }
                    StringBuilder v10 = Rh.C.v("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    v10.append(view2.getClass());
                    v10.append(str);
                    throw new IllegalStateException(v10.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f51011c = method;
                        this.f51012d = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f51011c.invoke(this.f51012d, view);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
        } catch (InvocationTargetException e11) {
            throw new IllegalStateException("Could not execute method for android:onClick", e11);
        }
    }
}
