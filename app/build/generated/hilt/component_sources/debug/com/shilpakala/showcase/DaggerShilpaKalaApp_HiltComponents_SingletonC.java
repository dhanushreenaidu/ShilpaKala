package com.shilpakala.showcase;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.shilpakala.showcase.data.local.ShilpaKalaDatabase;
import com.shilpakala.showcase.data.local.dao.ArtistDao;
import com.shilpakala.showcase.data.local.dao.SculptureDao;
import com.shilpakala.showcase.data.repository.FirebaseAuthRepositoryImpl;
import com.shilpakala.showcase.data.repository.GalleryRepositoryImpl;
import com.shilpakala.showcase.di.DatabaseModule;
import com.shilpakala.showcase.di.DatabaseModule_ProvideArtistDaoFactory;
import com.shilpakala.showcase.di.DatabaseModule_ProvideDatabaseFactory;
import com.shilpakala.showcase.di.DatabaseModule_ProvideSculptureDaoFactory;
import com.shilpakala.showcase.di.FirebaseModule;
import com.shilpakala.showcase.di.FirebaseModule_ProvideFirebaseAuthFactory;
import com.shilpakala.showcase.di.FirebaseModule_ProvideFirebaseFirestoreFactory;
import com.shilpakala.showcase.di.FirebaseModule_ProvideFirebaseStorageFactory;
import com.shilpakala.showcase.ui.screens.admin.AddArtistViewModel;
import com.shilpakala.showcase.ui.screens.admin.AddArtistViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.admin.AddSculptureViewModel;
import com.shilpakala.showcase.ui.screens.admin.AddSculptureViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.admin.AdminDashboardViewModel;
import com.shilpakala.showcase.ui.screens.admin.AdminDashboardViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.admin.EditSculptureViewModel;
import com.shilpakala.showcase.ui.screens.admin.EditSculptureViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.artisans.ArtisansViewModel;
import com.shilpakala.showcase.ui.screens.artisans.ArtisansViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardViewModel;
import com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.artist.ArtistProfileEditViewModel;
import com.shilpakala.showcase.ui.screens.artist.ArtistProfileEditViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.artist.ArtistViewModel;
import com.shilpakala.showcase.ui.screens.artist.ArtistViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.auth.AuthViewModel;
import com.shilpakala.showcase.ui.screens.auth.AuthViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.detail.DetailViewModel;
import com.shilpakala.showcase.ui.screens.detail.DetailViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.explore.ExploreViewModel;
import com.shilpakala.showcase.ui.screens.explore.ExploreViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.home.HomeViewModel;
import com.shilpakala.showcase.ui.screens.home.HomeViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.ui.screens.splash.SplashViewModel;
import com.shilpakala.showcase.ui.screens.splash.SplashViewModel_HiltModules_KeyModule_ProvideFactory;
import com.shilpakala.showcase.util.DataSeeder;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class DaggerShilpaKalaApp_HiltComponents_SingletonC {
  private DaggerShilpaKalaApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder databaseModule(DatabaseModule databaseModule) {
      Preconditions.checkNotNull(databaseModule);
      return this;
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder firebaseModule(FirebaseModule firebaseModule) {
      Preconditions.checkNotNull(firebaseModule);
      return this;
    }

    /**
     * @deprecated This module is declared, but an instance is not used in the component. This method is a no-op. For more, see https://dagger.dev/unused-modules.
     */
    @Deprecated
    public Builder hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule(
        HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule) {
      Preconditions.checkNotNull(hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule);
      return this;
    }

    public ShilpaKalaApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements ShilpaKalaApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ShilpaKalaApp_HiltComponents.ActivityRetainedC build() {
      return new ActivityRetainedCImpl(singletonCImpl);
    }
  }

  private static final class ActivityCBuilder implements ShilpaKalaApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public ShilpaKalaApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements ShilpaKalaApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public ShilpaKalaApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements ShilpaKalaApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public ShilpaKalaApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements ShilpaKalaApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public ShilpaKalaApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements ShilpaKalaApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public ShilpaKalaApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements ShilpaKalaApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public ShilpaKalaApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends ShilpaKalaApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends ShilpaKalaApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends ShilpaKalaApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends ShilpaKalaApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Set<String> getViewModelKeys() {
      return ImmutableSet.<String>of(AddArtistViewModel_HiltModules_KeyModule_ProvideFactory.provide(), AddSculptureViewModel_HiltModules_KeyModule_ProvideFactory.provide(), AdminDashboardViewModel_HiltModules_KeyModule_ProvideFactory.provide(), ArtisanDashboardViewModel_HiltModules_KeyModule_ProvideFactory.provide(), ArtisansViewModel_HiltModules_KeyModule_ProvideFactory.provide(), ArtistProfileEditViewModel_HiltModules_KeyModule_ProvideFactory.provide(), ArtistViewModel_HiltModules_KeyModule_ProvideFactory.provide(), AuthViewModel_HiltModules_KeyModule_ProvideFactory.provide(), DetailViewModel_HiltModules_KeyModule_ProvideFactory.provide(), EditSculptureViewModel_HiltModules_KeyModule_ProvideFactory.provide(), ExploreViewModel_HiltModules_KeyModule_ProvideFactory.provide(), HomeViewModel_HiltModules_KeyModule_ProvideFactory.provide(), SplashViewModel_HiltModules_KeyModule_ProvideFactory.provide());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }
  }

  private static final class ViewModelCImpl extends ShilpaKalaApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AddArtistViewModel> addArtistViewModelProvider;

    private Provider<AddSculptureViewModel> addSculptureViewModelProvider;

    private Provider<AdminDashboardViewModel> adminDashboardViewModelProvider;

    private Provider<ArtisanDashboardViewModel> artisanDashboardViewModelProvider;

    private Provider<ArtisansViewModel> artisansViewModelProvider;

    private Provider<ArtistProfileEditViewModel> artistProfileEditViewModelProvider;

    private Provider<ArtistViewModel> artistViewModelProvider;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<DetailViewModel> detailViewModelProvider;

    private Provider<EditSculptureViewModel> editSculptureViewModelProvider;

    private Provider<ExploreViewModel> exploreViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.addArtistViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.addSculptureViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.adminDashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.artisanDashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.artisansViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.artistProfileEditViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.artistViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.detailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.editSculptureViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.exploreViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
    }

    @Override
    public Map<String, Provider<ViewModel>> getHiltViewModelMap() {
      return ImmutableMap.<String, Provider<ViewModel>>builderWithExpectedSize(13).put("com.shilpakala.showcase.ui.screens.admin.AddArtistViewModel", ((Provider) addArtistViewModelProvider)).put("com.shilpakala.showcase.ui.screens.admin.AddSculptureViewModel", ((Provider) addSculptureViewModelProvider)).put("com.shilpakala.showcase.ui.screens.admin.AdminDashboardViewModel", ((Provider) adminDashboardViewModelProvider)).put("com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardViewModel", ((Provider) artisanDashboardViewModelProvider)).put("com.shilpakala.showcase.ui.screens.artisans.ArtisansViewModel", ((Provider) artisansViewModelProvider)).put("com.shilpakala.showcase.ui.screens.artist.ArtistProfileEditViewModel", ((Provider) artistProfileEditViewModelProvider)).put("com.shilpakala.showcase.ui.screens.artist.ArtistViewModel", ((Provider) artistViewModelProvider)).put("com.shilpakala.showcase.ui.screens.auth.AuthViewModel", ((Provider) authViewModelProvider)).put("com.shilpakala.showcase.ui.screens.detail.DetailViewModel", ((Provider) detailViewModelProvider)).put("com.shilpakala.showcase.ui.screens.admin.EditSculptureViewModel", ((Provider) editSculptureViewModelProvider)).put("com.shilpakala.showcase.ui.screens.explore.ExploreViewModel", ((Provider) exploreViewModelProvider)).put("com.shilpakala.showcase.ui.screens.home.HomeViewModel", ((Provider) homeViewModelProvider)).put("com.shilpakala.showcase.ui.screens.splash.SplashViewModel", ((Provider) splashViewModelProvider)).build();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.shilpakala.showcase.ui.screens.admin.AddArtistViewModel 
          return (T) new AddArtistViewModel(singletonCImpl.galleryRepositoryImplProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // com.shilpakala.showcase.ui.screens.admin.AddSculptureViewModel 
          return (T) new AddSculptureViewModel(singletonCImpl.galleryRepositoryImplProvider.get(), singletonCImpl.firebaseAuthRepositoryImplProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.shilpakala.showcase.ui.screens.admin.AdminDashboardViewModel 
          return (T) new AdminDashboardViewModel(singletonCImpl.galleryRepositoryImplProvider.get());

          case 3: // com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardViewModel 
          return (T) new ArtisanDashboardViewModel(singletonCImpl.firebaseAuthRepositoryImplProvider.get(), singletonCImpl.galleryRepositoryImplProvider.get());

          case 4: // com.shilpakala.showcase.ui.screens.artisans.ArtisansViewModel 
          return (T) new ArtisansViewModel(singletonCImpl.galleryRepositoryImplProvider.get());

          case 5: // com.shilpakala.showcase.ui.screens.artist.ArtistProfileEditViewModel 
          return (T) new ArtistProfileEditViewModel(singletonCImpl.galleryRepositoryImplProvider.get(), singletonCImpl.firebaseAuthRepositoryImplProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.shilpakala.showcase.ui.screens.artist.ArtistViewModel 
          return (T) new ArtistViewModel(singletonCImpl.galleryRepositoryImplProvider.get(), singletonCImpl.firebaseAuthRepositoryImplProvider.get());

          case 7: // com.shilpakala.showcase.ui.screens.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.firebaseAuthRepositoryImplProvider.get(), singletonCImpl.galleryRepositoryImplProvider.get(), singletonCImpl.dataSeederProvider.get());

          case 8: // com.shilpakala.showcase.ui.screens.detail.DetailViewModel 
          return (T) new DetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.galleryRepositoryImplProvider.get(), singletonCImpl.firebaseAuthRepositoryImplProvider.get());

          case 9: // com.shilpakala.showcase.ui.screens.admin.EditSculptureViewModel 
          return (T) new EditSculptureViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.galleryRepositoryImplProvider.get(), singletonCImpl.firebaseAuthRepositoryImplProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 10: // com.shilpakala.showcase.ui.screens.explore.ExploreViewModel 
          return (T) new ExploreViewModel(singletonCImpl.galleryRepositoryImplProvider.get());

          case 11: // com.shilpakala.showcase.ui.screens.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.galleryRepositoryImplProvider.get(), singletonCImpl.firebaseAuthRepositoryImplProvider.get(), singletonCImpl.dataSeederProvider.get());

          case 12: // com.shilpakala.showcase.ui.screens.splash.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.dataSeederProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends ShilpaKalaApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;

      initialize();

    }

    @SuppressWarnings("unchecked")
    private void initialize() {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends ShilpaKalaApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends ShilpaKalaApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<FirebaseFirestore> provideFirebaseFirestoreProvider;

    private Provider<FirebaseStorage> provideFirebaseStorageProvider;

    private Provider<ShilpaKalaDatabase> provideDatabaseProvider;

    private Provider<SculptureDao> provideSculptureDaoProvider;

    private Provider<ArtistDao> provideArtistDaoProvider;

    private Provider<GalleryRepositoryImpl> galleryRepositoryImplProvider;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private Provider<FirebaseAuthRepositoryImpl> firebaseAuthRepositoryImplProvider;

    private Provider<DataSeeder> dataSeederProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideFirebaseFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 1));
      this.provideFirebaseStorageProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseStorage>(singletonCImpl, 2));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<ShilpaKalaDatabase>(singletonCImpl, 4));
      this.provideSculptureDaoProvider = DoubleCheck.provider(new SwitchingProvider<SculptureDao>(singletonCImpl, 3));
      this.provideArtistDaoProvider = DoubleCheck.provider(new SwitchingProvider<ArtistDao>(singletonCImpl, 5));
      this.galleryRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<GalleryRepositoryImpl>(singletonCImpl, 0));
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 7));
      this.firebaseAuthRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuthRepositoryImpl>(singletonCImpl, 6));
      this.dataSeederProvider = DoubleCheck.provider(new SwitchingProvider<DataSeeder>(singletonCImpl, 8));
    }

    @Override
    public void injectShilpaKalaApp(ShilpaKalaApp shilpaKalaApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.shilpakala.showcase.data.repository.GalleryRepositoryImpl 
          return (T) new GalleryRepositoryImpl(singletonCImpl.provideFirebaseFirestoreProvider.get(), singletonCImpl.provideFirebaseStorageProvider.get(), singletonCImpl.provideSculptureDaoProvider.get(), singletonCImpl.provideArtistDaoProvider.get());

          case 1: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) FirebaseModule_ProvideFirebaseFirestoreFactory.provideFirebaseFirestore();

          case 2: // com.google.firebase.storage.FirebaseStorage 
          return (T) FirebaseModule_ProvideFirebaseStorageFactory.provideFirebaseStorage();

          case 3: // com.shilpakala.showcase.data.local.dao.SculptureDao 
          return (T) DatabaseModule_ProvideSculptureDaoFactory.provideSculptureDao(singletonCImpl.provideDatabaseProvider.get());

          case 4: // com.shilpakala.showcase.data.local.ShilpaKalaDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.shilpakala.showcase.data.local.dao.ArtistDao 
          return (T) DatabaseModule_ProvideArtistDaoFactory.provideArtistDao(singletonCImpl.provideDatabaseProvider.get());

          case 6: // com.shilpakala.showcase.data.repository.FirebaseAuthRepositoryImpl 
          return (T) new FirebaseAuthRepositoryImpl(singletonCImpl.provideFirebaseAuthProvider.get(), singletonCImpl.provideFirebaseFirestoreProvider.get());

          case 7: // com.google.firebase.auth.FirebaseAuth 
          return (T) FirebaseModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 8: // com.shilpakala.showcase.util.DataSeeder 
          return (T) new DataSeeder(singletonCImpl.galleryRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
