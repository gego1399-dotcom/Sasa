package kotlin.text;

import androidx.room.I;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.D;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;

/* loaded from: classes4.dex */
public final class i implements MatchResult {

    /* renamed from: a, reason: collision with root package name */
    public final Matcher f50946a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f50947b;

    /* renamed from: c, reason: collision with root package name */
    public final h f50948c;

    /* renamed from: d, reason: collision with root package name */
    public D f50949d;

    public i(Matcher matcher, CharSequence input) {
        Intrinsics.d(input, "input");
        this.f50946a = matcher;
        this.f50947b = input;
        this.f50948c = new h(0, this);
    }

    @Override // kotlin.text.MatchResult
    public final Qj.g a() {
        Matcher matcher = this.f50946a;
        return I.U1(matcher.start(), matcher.end());
    }

    @Override // kotlin.text.MatchResult
    public final h b() {
        return this.f50948c;
    }

    @Override // kotlin.text.MatchResult
    public final MatchResult.Destructured getDestructured() {
        return new MatchResult.Destructured(this);
    }

    @Override // kotlin.text.MatchResult
    public final List getGroupValues() {
        if (this.f50949d == null) {
            this.f50949d = new D(this);
        }
        D d7 = this.f50949d;
        Intrinsics.checkNotNull(d7);
        return d7;
    }

    @Override // kotlin.text.MatchResult
    public final String getValue() {
        String group = this.f50946a.group();
        Intrinsics.c(group, "group(...)");
        return group;
    }

    @Override // kotlin.text.MatchResult
    public final i next() {
        Matcher matcher = this.f50946a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f50947b;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        Intrinsics.c(matcher2, "matcher(...)");
        return K0.c.i(matcher2, end, charSequence);
    }
}
