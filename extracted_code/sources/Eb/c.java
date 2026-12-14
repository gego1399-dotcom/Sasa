package Eb;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import tc.InterfaceC4867c;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements InterfaceC4867c {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ c f4170b = new c(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c f4171c = new c(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4172a;

    public /* synthetic */ c(int i10) {
        this.f4172a = i10;
    }

    @Override // tc.InterfaceC4867c
    public final Object e(Task task) {
        switch (this.f4172a) {
            case 0:
                if (task.m()) {
                    return (Bundle) task.j();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    "Error making request: ".concat(String.valueOf(task.i()));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.i());
            default:
                Intent intent = (Intent) ((Bundle) task.j()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
        }
    }
}
