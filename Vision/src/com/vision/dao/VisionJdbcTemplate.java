package com.vision.dao;

import java.io.StringWriter;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.jdbc.core.ArgumentPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;

public class VisionJdbcTemplate extends JdbcTemplate {
	
	/**
	 * Create a new ArgPreparedStatementSetter using the args passed in. This method allows the
	 * creation to be overridden by sub-classes.
	 * @param args object array with arguments
	 * @return the new PreparedStatementSetter
	 */
	protected PreparedStatementSetter newArgPreparedStatementSetter(Object[] args) {
		return new NullArgPreparedStatementSetter(args);
	}
	
	public class NullArgPreparedStatementSetter extends ArgumentPreparedStatementSetter{
		private final Object[] args;
		
		public NullArgPreparedStatementSetter(Object[] args) {
			super(args);
			this.args = args;
		}
		public void setValues(PreparedStatement ps) throws SQLException {
			if (this.args != null) {
				for (int i = 0; i < this.args.length; i++) {
					Object arg = this.args[i];
					if(arg != null && isStringValue(arg.getClass()) && String.valueOf(arg).isEmpty()){
						arg = null;
					}
					doSetValue(ps, i + 1, arg);
				}
			}
		}
	}
	
	protected static boolean isStringValue(Class inValueType) {
		// Consider any CharSequence (including StringBuffer and StringBuilder) as a String.
		return (CharSequence.class.isAssignableFrom(inValueType) ||
				StringWriter.class.isAssignableFrom(inValueType));
	}

}

