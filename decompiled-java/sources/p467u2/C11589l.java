package p467u2;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: u2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C11589l implements InterfaceC11588k {

    /* JADX INFO: renamed from: a */
    public final LocaleList f42405a;

    public C11589l(Object obj) {
        this.f42405a = (LocaleList) obj;
    }

    @Override // p467u2.InterfaceC11588k
    /* JADX INFO: renamed from: a */
    public String mo44999a() {
        return this.f42405a.toLanguageTags();
    }

    @Override // p467u2.InterfaceC11588k
    /* JADX INFO: renamed from: b */
    public Object mo45000b() {
        return this.f42405a;
    }

    public boolean equals(Object obj) {
        return this.f42405a.equals(((InterfaceC11588k) obj).mo45000b());
    }

    @Override // p467u2.InterfaceC11588k
    public Locale get(int i10) {
        return this.f42405a.get(i10);
    }

    public int hashCode() {
        return this.f42405a.hashCode();
    }

    @Override // p467u2.InterfaceC11588k
    public boolean isEmpty() {
        return this.f42405a.isEmpty();
    }

    @Override // p467u2.InterfaceC11588k
    public int size() {
        return this.f42405a.size();
    }

    public String toString() {
        return this.f42405a.toString();
    }
}
