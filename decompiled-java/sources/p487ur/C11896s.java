package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.shared.p054ui.PersonaTextInputLayout;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C11896s implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final PersonaTextInputLayout f43618a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final PersonaTextInputLayout f43619b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final AutoCompleteTextView f43620c;

    public C11896s(@NonNull PersonaTextInputLayout personaTextInputLayout, @NonNull PersonaTextInputLayout personaTextInputLayout2, @NonNull AutoCompleteTextView autoCompleteTextView) {
        this.f43618a = personaTextInputLayout;
        this.f43619b = personaTextInputLayout2;
        this.f43620c = autoCompleteTextView;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11896s m46041a(@NonNull View view) {
        PersonaTextInputLayout personaTextInputLayout = (PersonaTextInputLayout) view;
        int i10 = C9770f.f36740J0;
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) C10881b.m43000a(view, i10);
        if (autoCompleteTextView != null) {
            return new C11896s(personaTextInputLayout, personaTextInputLayout, autoCompleteTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11896s m46042c(@NonNull LayoutInflater layoutInflater) {
        return m46043d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11896s m46043d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36834t, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46041a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PersonaTextInputLayout getRoot() {
        return this.f43618a;
    }
}
