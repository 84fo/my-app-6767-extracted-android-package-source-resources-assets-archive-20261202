package lt;

import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import fo.C5272f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mt.C8383c;

/* JADX INFO: renamed from: lt.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7695f implements AbstractC7694e.a {

    /* JADX INFO: renamed from: a */
    public final Context f29302a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC7699j> f29303b = new ArrayList(3);

    /* JADX INFO: renamed from: c */
    public TextView.BufferType f29304c = TextView.BufferType.SPANNABLE;

    /* JADX INFO: renamed from: d */
    public boolean f29305d = true;

    public C7695f(@NonNull Context context) {
        this.f29302a = context;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static List<InterfaceC7699j> m31786b(@NonNull List<InterfaceC7699j> list) {
        return new C7706q(list).m31830b();
    }

    @Override // lt.AbstractC7694e.a
    @NonNull
    /* JADX INFO: renamed from: a */
    public AbstractC7694e.a mo31785a(@NonNull InterfaceC7699j interfaceC7699j) {
        this.f29303b.add(interfaceC7699j);
        return this;
    }

    @Override // lt.AbstractC7694e.a
    @NonNull
    public AbstractC7694e build() {
        if (this.f29303b.isEmpty()) {
            throw new IllegalStateException("No plugins were added to this builder. Use #usePlugin method to add them");
        }
        List<InterfaceC7699j> listM31786b = m31786b(this.f29303b);
        C5272f.a aVar = new C5272f.a();
        C8383c.a aVarM34117i = C8383c.m34117i(this.f29302a);
        C7696g.a aVar2 = new C7696g.a();
        C7704o.a aVar3 = new C7704o.a();
        C7701l.a aVar4 = new C7701l.a();
        for (InterfaceC7699j interfaceC7699j : listM31786b) {
            interfaceC7699j.mo31773h(aVar);
            interfaceC7699j.mo31769a(aVarM34117i);
            interfaceC7699j.mo31775j(aVar2);
            interfaceC7699j.mo31804g(aVar3);
            interfaceC7699j.mo31802b(aVar4);
        }
        C7696g c7696gM31799h = aVar2.m31799h(aVarM34117i.m34161z(), aVar4.build());
        return new C7698i(this.f29304c, null, aVar.m24408k(), AbstractC7703n.m31821b(aVar3, c7696gM31799h), c7696gM31799h, Collections.unmodifiableList(listM31786b), this.f29305d);
    }
}
