package lt;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.NonNull;
import fo.C5272f;
import java.util.Iterator;
import java.util.List;
import p111eo.AbstractC4377s;

/* JADX INFO: renamed from: lt.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7698i extends AbstractC7694e {

    /* JADX INFO: renamed from: a */
    public final TextView.BufferType f29320a;

    /* JADX INFO: renamed from: b */
    public final C5272f f29321b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7703n f29322c;

    /* JADX INFO: renamed from: d */
    public final C7696g f29323d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC7699j> f29324e;

    /* JADX INFO: renamed from: f */
    public final boolean f29325f;

    public C7698i(@NonNull TextView.BufferType bufferType, AbstractC7694e.b bVar, @NonNull C5272f c5272f, @NonNull AbstractC7703n abstractC7703n, @NonNull C7696g c7696g, @NonNull List<InterfaceC7699j> list, boolean z10) {
        this.f29320a = bufferType;
        this.f29321b = c5272f;
        this.f29322c = abstractC7703n;
        this.f29323d = c7696g;
        this.f29324e = list;
        this.f29325f = z10;
    }

    @Override // lt.AbstractC7694e
    /* JADX INFO: renamed from: c */
    public void mo31782c(@NonNull TextView textView, @NonNull String str) {
        mo31783d(textView, mo31784e(str));
    }

    @Override // lt.AbstractC7694e
    /* JADX INFO: renamed from: d */
    public void mo31783d(@NonNull TextView textView, @NonNull Spanned spanned) {
        Iterator<InterfaceC7699j> it = this.f29324e.iterator();
        while (it.hasNext()) {
            it.next().mo31805k(textView, spanned);
        }
        textView.setText(spanned, this.f29320a);
        Iterator<InterfaceC7699j> it2 = this.f29324e.iterator();
        while (it2.hasNext()) {
            it2.next().mo31803c(textView);
        }
    }

    @Override // lt.AbstractC7694e
    @NonNull
    /* JADX INFO: renamed from: e */
    public Spanned mo31784e(@NonNull String str) {
        Spanned spannedM31801g = m31801g(m31800f(str));
        return (TextUtils.isEmpty(spannedM31801g) && this.f29325f && !TextUtils.isEmpty(str)) ? new SpannableStringBuilder(str) : spannedM31801g;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public AbstractC4377s m31800f(@NonNull String str) {
        Iterator<InterfaceC7699j> it = this.f29324e.iterator();
        while (it.hasNext()) {
            str = it.next().mo31772f(str);
        }
        return this.f29321b.m24396b(str);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public Spanned m31801g(@NonNull AbstractC4377s abstractC4377s) {
        Iterator<InterfaceC7699j> it = this.f29324e.iterator();
        while (it.hasNext()) {
            it.next().mo31774i(abstractC4377s);
        }
        InterfaceC7702m interfaceC7702mMo31822a = this.f29322c.mo31822a();
        abstractC4377s.mo21286a(interfaceC7702mMo31822a);
        Iterator<InterfaceC7699j> it2 = this.f29324e.iterator();
        while (it2.hasNext()) {
            it2.next().mo31770d(abstractC4377s, interfaceC7702mMo31822a);
        }
        return interfaceC7702mMo31822a.builder().m31845l();
    }
}
