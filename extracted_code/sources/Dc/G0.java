package dc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class G0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f41923a;

    /* renamed from: b, reason: collision with root package name */
    public final I7 f41924b;

    public G0(int i10, I7 i72) {
        this.f41923a = i10;
        this.f41924b = i72;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        o1 o1Var = o1.f42197h;
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(j1VarArr.length == 1);
        Preconditions.checkArgument(j1VarArr[0] instanceof s1);
        try {
            C2943x0 P5 = AbstractC2931r0.P(new JSONArray(((s1) j1VarArr[0]).f42259b).getJSONArray(0));
            P5.f42291a = this.f41924b;
            return this.f41923a == 0 ? o1Var : P5.a(i72, new j1[0]);
        } catch (JSONException e10) {
            AbstractC2931r0.o("Unable to convert Custom Pixie to instruction", e10);
            return o1Var;
        }
    }
}
