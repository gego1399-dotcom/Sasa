package p;

import android.view.ActionMode;
import android.view.SearchEvent;
import android.view.Window;

/* renamed from: p.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4553k {
    public static boolean a(Window.Callback callback, SearchEvent searchEvent) {
        return callback.onSearchRequested(searchEvent);
    }

    public static ActionMode b(Window.Callback callback, ActionMode.Callback callback2, int i10) {
        return callback.onWindowStartingActionMode(callback2, i10);
    }
}
