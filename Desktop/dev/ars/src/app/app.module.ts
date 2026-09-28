import { ErrorHandler, NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HeaderComponent } from './layout/header/header.component';
import { FooterComponent } from './layout/footer/footer.component';
import { AuthInterceptor } from './core/interceptors/auth.interceptor';
import { ErrorInterceptor } from './core/interceptors/error.interceptor';
import { GlobalErrorHandler } from './core/error-handlers/global-error-handler';
import { HomeComponent } from './pages/home/home.component';
import { AboutUsComponent } from './pages/about-us/about-us.component';
import { CommitteeComponent } from './pages/committee/committee.component';
import { EventsComponent } from './pages/events/events.component';
import { GalleryComponent } from './pages/gallery/gallery.component';
import { ContactUsComponent } from './pages/contact-us/contact-us.component';
import { LoginComponent } from './pages/login/login.component';
import { RegisterComponent } from './pages/register/register.component';
import { ForgotPasswordComponent } from './pages/forgot-password/forgot-password.component';
import { AdminComponent } from './pages/admin/admin.component';
import { ResetPasswordComponent } from './pages/reset-password/reset-password.component';
import { VerifyEmailComponent } from './pages/verify-email/verify-email.component';
import { UserManagementComponent } from './pages/admin/user-management/user-management.component';
import { PageManagementComponent } from './pages/admin/page-management/page-management.component';
import { PageContentEditorComponent } from './pages/admin/page-content-editor/page-content-editor.component';
import { AdminEventsComponent } from './pages/admin/admin-events/admin-events.component';
import { AdminGalleryComponent } from './pages/admin/admin-gallery/admin-gallery.component';

@NgModule({
  declarations: [
    AppComponent,
    HeaderComponent,
    FooterComponent,
    HomeComponent,
    AboutUsComponent,
    CommitteeComponent,
    EventsComponent,
    GalleryComponent,
    ContactUsComponent,
    LoginComponent,
    RegisterComponent,
    ForgotPasswordComponent,
    AdminComponent,
    ResetPasswordComponent,
    VerifyEmailComponent,
    UserManagementComponent,
    PageManagementComponent,
    PageContentEditorComponent,
    AdminEventsComponent,
    AdminGalleryComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true },
    { provide: HTTP_INTERCEPTORS, useClass: ErrorInterceptor, multi: true },
    { provide: ErrorHandler, useClass: GlobalErrorHandler }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }
