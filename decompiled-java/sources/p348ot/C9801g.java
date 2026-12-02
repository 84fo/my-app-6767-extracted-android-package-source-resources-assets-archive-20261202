package p348ot;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import lt.InterfaceC7692c;
import mt.C8383c;

/* JADX INFO: renamed from: ot.g */
/* JADX INFO: loaded from: classes3.dex */
public class C9801g extends URLSpan {

    /* JADX INFO: renamed from: a */
    public final C8383c f36908a;

    /* JADX INFO: renamed from: b */
    public final String f36909b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7692c f36910c;

    public C9801g(@NonNull C8383c c8383c, @NonNull String str, @NonNull InterfaceC7692c interfaceC7692c) {
        super(str);
        this.f36908a = c8383c;
        this.f36909b = str;
        this.f36910c = interfaceC7692c;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        this.f36910c.mo31778a(view, this.f36909b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        this.f36908a.m34123f(textPaint);
    }
}
