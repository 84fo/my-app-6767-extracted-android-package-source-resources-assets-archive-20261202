package pk;

import android.content.Context;
import android.view.View;
import p340ok.C9713i;

/* JADX INFO: renamed from: pk.c */
/* JADX INFO: loaded from: classes2.dex */
public class C10060c extends AbstractC10058a {
    public C10060c(Context context, String str, String str2, int i10, int i11) {
        super(str, context, str2, i10, i11);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Context context = this.f37822b;
        if (context != null) {
            C9713i.m38929b(context);
        }
    }
}
