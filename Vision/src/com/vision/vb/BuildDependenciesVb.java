package com.vision.vb;

public class BuildDependenciesVb extends CommonVb{
		private String	buildModule	= "";
		private String	dependentBuild = "";
		private String	dependencyType = "";
		private int	dependencyTypeAt = 0;
		private String	errorType = "";
		private int	errorTypeAt = 0;
		private String	waitTime = "";
		private String buildModuleDesc = "";
		
		public String getBuildModule() {
			return buildModule;
		}
		public void setBuildModule(String buildModule) {
			this.buildModule = buildModule;
		}
		public String getDependentBuild() {
			return dependentBuild;
		}
		public void setDependentBuild(String dependentBuild) {
			this.dependentBuild = dependentBuild;
		}
		public String getDependencyType() {
			return dependencyType;
		}
		public void setDependencyType(String dependencyType) {
			this.dependencyType = dependencyType;
		}
		public int getDependencyTypeAt() {
			return dependencyTypeAt;
		}
		public void setDependencyTypeAt(int dependencyTypeAt) {
			this.dependencyTypeAt = dependencyTypeAt;
		}
		public String getErrorType() {
			return errorType;
		}
		public void setErrorType(String errorType) {
			this.errorType = errorType;
		}
		public int getErrorTypeAt() {
			return errorTypeAt;
		}
		public void setErrorTypeAt(int errorTypeAt) {
			this.errorTypeAt = errorTypeAt;
		}
		public String getWaitTime() {
			return waitTime;
		}
		public void setWaitTime(String waittime) {
			this.waitTime = waittime;
		}
		public String getBuildModuleDesc() {
			return buildModuleDesc;
		}
		public void setBuildModuleDesc(String buildmoduleDesc) {
			this.buildModuleDesc = buildmoduleDesc;
		}
}
