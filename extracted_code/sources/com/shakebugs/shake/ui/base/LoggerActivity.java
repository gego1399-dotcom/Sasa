package com.shakebugs.shake.ui.base;

import android.os.Bundle;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l.AbstractActivityC4104k;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/shakebugs/shake/ui/base/LoggerActivity;", "Ll/k;", "", "layout", "<init>", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "", SystemEvent.STATE_APP_LAUNCHED, "(Landroid/os/Bundle;)V", "onStart", "()V", SystemEvent.STATE_FOREGROUND, SystemEvent.STATE_BACKGROUND, "onStop", "onDestroy", "outState", "onSaveInstanceState", "shake_productionRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public class LoggerActivity extends AbstractActivityC4104k {
    public LoggerActivity(int i10) {
        super(i10);
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        d4.a("ShakeActivity onCreate called");
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d4.a("ShakeActivity onDestroy called");
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onPause() {
        super.onPause();
        d4.a("ShakeActivity onPause called");
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onResume() {
        super.onResume();
        d4.a("ShakeActivity onResume called");
    }

    @Override // e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.d(outState, "outState");
        super.onSaveInstanceState(outState);
        d4.a("ShakeActivity onSaveInstanceState called");
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        d4.a("ShakeActivity onStart called");
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStop() {
        super.onStop();
        d4.a("ShakeActivity onStop called");
    }
}
