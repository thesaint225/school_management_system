/**
 * Central API configuration for the School Management System frontend.
 * Single source of truth for backend REST API base URLs.
 */
const API_BASE_URL = 'http://localhost:8080/api';

const API_ENDPOINTS = Object.freeze({
  students: `${API_BASE_URL}/students`,
  teachers: `${API_BASE_URL}/teachers`,
  classes: `${API_BASE_URL}/classes`,
  subjects: `${API_BASE_URL}/subjects`,
  calendar: `${API_BASE_URL}/calendar`,
  results: `${API_BASE_URL}/results`,
});

export {
  API_BASE_URL,
  API_ENDPOINTS,
};
