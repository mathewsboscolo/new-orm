package com.github.mathews.dependency;

import com.github.mathews.helper.Urls;
import com.google.common.base.Objects;
import org.jetbrains.annotations.NotNull;

public final class DOptions {

	@NotNull
	private String  customRepository;
	private boolean alwaysUpdate;


	DOptions(@NotNull String customRepository, boolean alwaysUpdate) {
		this.customRepository = customRepository;
		this.alwaysUpdate = alwaysUpdate;
	}


	@NotNull
	public String getCustomRepository() {
		return customRepository;
	}

	public void setCustomRepository(@NotNull String customRepository) {
		this.customRepository = Urls.fixUrl(customRepository);
	}

	public boolean isAlwaysUpdate() {
		return alwaysUpdate;
	}

	public void setAlwaysUpdate(boolean alwaysUpdate) {
		this.alwaysUpdate = alwaysUpdate;
	}


	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof DOptions)) return false;
		DOptions dOptions = (DOptions) o;
		return isAlwaysUpdate() == dOptions.isAlwaysUpdate() &&
				Objects.equal(getCustomRepository(), dOptions.getCustomRepository());
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(getCustomRepository(), isAlwaysUpdate());
	}

}